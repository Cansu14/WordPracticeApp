import { createClient } from "https://esm.sh/@supabase/supabase-js@2.49.1"

const corsHeaders = {
  "Access-Control-Allow-Origin": "*",
  "Access-Control-Allow-Headers": "authorization, x-client-info, apikey, content-type",
}

type ResolveBody = { term?: string; persist?: boolean }

type PoolRow = { id: string; term: string; translation: string }

function jsonResponse(body: Record<string, unknown>, status = 200) {
  return new Response(JSON.stringify(body), {
    status,
    headers: { ...corsHeaders, "Content-Type": "application/json" },
  })
}

async function translateEnToTr(term: string, apiKey: string): Promise<string | null> {
  const url = new URL("https://translation.googleapis.com/language/translate/v2")
  url.searchParams.set("key", apiKey)
  const response = await fetch(url.toString(), {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      q: term,
      source: "en",
      target: "tr",
      format: "text",
    }),
  })
  if (!response.ok) {
    console.error("Google Translate error", response.status, await response.text())
    return null
  }
  const payload = await response.json()
  const translated = payload?.data?.translations?.[0]?.translatedText
  if (typeof translated !== "string") return null
  const trimmed = translated.trim()
  return trimmed.length > 0 ? trimmed : null
}

async function findPoolWord(admin: ReturnType<typeof createClient>, term: string): Promise<PoolRow | null> {
  const normalized = term.trim().toLowerCase()
  const { data: rpcData, error: rpcError } = await admin.rpc("find_pool_word_by_term", { p_term: term })
  if (!rpcError && rpcData) {
    const row = Array.isArray(rpcData) ? rpcData[0] : rpcData
    if (row?.id && row?.translation) return row as PoolRow
  }
  const { data: allRows, error: listError } = await admin.from("pool_words").select("id, term, translation")
  if (listError || !allRows) {
    console.error("pool_words list", listError)
    return null
  }
  return (
    allRows.find((row) => typeof row.term === "string" && row.term.trim().toLowerCase() === normalized) as
      | PoolRow
      | undefined
  ) ?? null
}

Deno.serve(async (req) => {
  if (req.method === "OPTIONS") {
    return new Response("ok", { headers: corsHeaders })
  }
  if (req.method !== "POST") {
    return jsonResponse({ error: "Method not allowed" }, 405)
  }

  const supabaseUrl = Deno.env.get("SUPABASE_URL")
  const supabaseAnonKey = Deno.env.get("SUPABASE_ANON_KEY")
  const serviceRoleKey = Deno.env.get("SUPABASE_SERVICE_ROLE_KEY")
  const googleKey = Deno.env.get("GOOGLE_TRANSLATE_API_KEY")

  if (!supabaseUrl || !supabaseAnonKey || !serviceRoleKey) {
    return jsonResponse({ error: "Server misconfigured" }, 500)
  }

  const authHeader = req.headers.get("Authorization")
  if (!authHeader) {
    return jsonResponse({ error: "Unauthorized" }, 401)
  }

  const userClient = createClient(supabaseUrl, supabaseAnonKey, {
    global: { headers: { Authorization: authHeader } },
  })
  const { data: userData, error: userError } = await userClient.auth.getUser()
  if (userError || !userData.user) {
    return jsonResponse({ error: "Unauthorized" }, 401)
  }

  let body: ResolveBody
  try {
    body = await req.json()
  } catch {
    return jsonResponse({ error: "Invalid JSON" }, 400)
  }

  const term = body.term?.trim() ?? ""
  if (term.length === 0) {
    return jsonResponse({ error: "term required" }, 400)
  }
  const persist = body.persist !== false

  const admin = createClient(supabaseUrl, serviceRoleKey)

  const existing = await findPoolWord(admin, term)
  if (existing) {
    return jsonResponse({
      status: "resolved",
      translation: existing.translation,
      pool_word_id: existing.id,
    })
  }

  if (!googleKey) {
    console.error("GOOGLE_TRANSLATE_API_KEY is not set on Edge Function secrets")
    return jsonResponse({ status: "missing" })
  }

  const translation = await translateEnToTr(term, googleKey)
  if (!translation) {
    return jsonResponse({ status: "missing" })
  }

  if (!persist) {
    return jsonResponse({
      status: "resolved",
      translation,
      pool_word_id: null,
    })
  }

  const { data: inserted, error: insertError } = await admin
    .from("pool_words")
    .insert({ term, translation })
    .select("id, term, translation")
    .single()

  if (insertError) {
    if (insertError.code === "23505") {
      const retry = await findPoolWord(admin, term)
      if (retry) {
        return jsonResponse({
          status: "resolved",
          translation: retry.translation,
          pool_word_id: retry.id,
        })
      }
    }
    console.error("pool_words insert", insertError)
    return jsonResponse({ status: "missing" })
  }

  return jsonResponse({
    status: "resolved",
    translation: inserted.translation,
    pool_word_id: inserted.id,
  })
})
