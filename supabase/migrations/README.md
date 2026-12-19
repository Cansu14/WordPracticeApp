# Supabase migrations

**Supabase Dashboard → SQL Editor:** her dosyayı **sırayla** aç, tüm içeriği yapıştır, **Run**. Dosya başına bir kez yeter; 2 ve 3 tekrar çalıştırılabilir.

| Sıra | Dosya | Ne yapar |
|------|--------|----------|
| 1 | `20260310120000_initial_word_practice_schema.sql` | `profiles`, auth trigger, eski `word_decks` / `words` |
| 2 | `20260320140000_home_repair_idempotent.sql` | pool, WOTD, `user_words`, `user_categories`, practice, RLS, RPC’ler, **13 pool kelime** |
| 3 | `20260322100000_demo_library.sql` | **13 pool kelime** (eksikleri ekler) + `ensure_demo_user_words` — kütüphane **10’dan azsa** pool’dan tamamlar |
| 4 | `20260328120000_add_word_auto_translation.sql` | Boş çeviriyle `user_words`, `find_pool_word_by_term`, pool `term` unique |
| 5 | `20260329120000_drop_legacy_word_decks.sql` | Kullanılmayan eski `words` + `word_decks` tablolarını kaldırır (`profiles` kalır) |
| 6 | `20260401120000_practice_session_stats.sql` | Practice skor kolonları (`challenge_mode`, correct/wrong/…) + eski `complete_practice_session` RPC drop |
| 7 | `20260402100000_practice_check_vs_daily.sql` | `counts_for_daily` + `get_home_summary` yalnızca daily satırları sayar (Check ≠ Finish) |
| 8 | `20260403120000_starter_categories_pool.sql` | Havuz: Conjunctions / Travel / Art (20’şer B1–B2) + yeni kullanıcıya 3 kategori seed |
| 9 | `20260404120000_pool_b1_b2_common_500.sql` | Havuz: ~500 yaygın B1–B2 EN→TR (API’siz; mevcut term’leri atlar) |
| 10 | `20260405120000_starter_category_names_en.sql` | Starter klasör adları EN: Conjunctions / Travel / Art (+ mevcut TR adları rename) |
| 11 | `20260406120000_home_recent_words_limit_5.sql` | Home “Recently added” en fazla 5 kelime |

## Edge Function: `resolve-word-translation`

Add Word çevirisi: önce `pool_words`, yoksa Google Cloud Translation (secret).

Body: `{ "term": "...", "persist": true|false }`. Preview `persist: false` (çeviriyi döner, `pool_words`’e yazmaz). Save `persist: true` (yoksa pool’a insert).

1. Dashboard → **SQL Editor** → **4. migration** dosyasını Run.
2. **Edge Functions → Secrets:** `GOOGLE_TRANSLATE_API_KEY` (GCP Translation API key).
3. CLI (repo kökünde): `supabase functions deploy resolve-word-translation --project-ref vulxnijytooqcprlxoju`

Uygulama sırası: **pool** → **Edge** (yalnızca Google Translate). Pool’da yoksa Edge deploy + `GOOGLE_TRANSLATE_API_KEY` şart; aksi halde “Çeviri bulunamadı”. Detay: `docs/edge-function-deploy.md`.

## `profiles already exists` hatası

**1. dosyayı atla.** Muhtemelen 2 zaten uygulandı; yine de **2’yi** bir kez çalıştırmak güvenli (idempotent). Sonra mutlaka **3**.

## Eski / silinen migration’lar

Aşağıdakileri SQL Editor’da **tekrar çalıştırma** (repo’dan kaldırıldı, 3. dosyada birleşti):

- `20260323100000_demo_more_categories.sql`
- `20260324100000_demo_seed_only_empty_library.sql`
- `20260325100000_demo_ten_pool_words.sql`

Run sonrası birkaç saniye bekle (PostgREST şema yeniler).

## Uygulamada starter kelimeleri görmek

1. **8. dosyayı** SQL Editor’da **Run** et (havuz + `seed_starter_library_for_user` / `ensure_demo_user_words`).
2. Uygulamayı **yeniden yükle** (demo flag `v3` — bir kez RPC çalışır).
3. Home veya Words aç → **Conjunctions / Travel / Art** + 60 kelime gelir.
4. Zaten seed aldıysan **10. dosyayı** da Run et (TR klasör adlarını EN’ye çevirir).

Yeni kayıt: `handle_new_user` trigger’ı signup’ta aynı seed’i çalıştırır.

Elle: JWT’li oturumda `select public.ensure_demo_user_words();`