---
name: call-supabase
description: Call WordPractice Supabase Auth or PostgREST from the data layer via supabase-kt. Use when adding login, session, or vocabulary reads. Never from UI.
---

# Call Supabase

Project: `vulxnijytooqcprlxoju`. UI never imports `supabase-kt`.

## Split

| Piece | Lives in | Does |
| --- | --- | --- |
| Use case + repository interface | `domain` | Product operations |
| Repository implementation | `data` | `SupabaseClient` Auth / PostgREST |
| ViewModel | `presentation` | `sendIntent()` + use cases only |
| Keys | `local.properties` | `supabase.url`, `supabase.anonKey` |

## Rules

- Publishable or anon key only. Never service_role.
- Single client: Koin `SupabaseClient` from `createWordPracticeSupabaseClient`.
- If a table or column is missing, stop and add SQL in Supabase first.