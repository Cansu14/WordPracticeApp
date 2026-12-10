# Supabase migrations

Run via **Supabase Dashboard → SQL Editor** (in order). Files in this folder are the only ones you need in git.

| Order | File | Run when |
|-------|------|----------|
| 1 | `20260310120000_initial_word_practice_schema.sql` | **Once** — profiles, auth trigger, legacy `word_decks` / `words`. Skip if `profiles` already exists. |
| 2 | `20260320140000_home_repair_idempotent.sql` | **Once** (safe to re-run) — pool, WOTD, user words, practice, `get_home_summary`, RLS, pool seed |
| 3 | `20260322100000_demo_preview_library.sql` | **Once** (safe to re-run) — `ensure_demo_user_words` (sample words for Home preview) |
| 4 | `20260323100000_demo_more_categories.sql` | **Once** (safe to re-run) — extends demo to **11 categories** (Set Category scroll) |

## Removed from repo (do not restore)

| File | Why |
|------|-----|
| `20260320130000_home_pool_user_words_practice.sql` | Replaced by `20260320140000` (idempotent). |
| `20260321120000_set_category_and_demo_words.sql` | Merged into `20260322100000`; app uses PostgREST on `user_categories` / `user_words`, not those RPCs. |

Delete any duplicate snippets in the SQL Editor that were copied from removed files.

## If `profiles already exists`

Skip file 1. You likely already ran 2; run **3** then **4** for demo data, or re-run **4** anytime to add categories and refresh the function.

After SQL changes, wait a few seconds so PostgREST reloads (`get_home_summary`, `add_today_wotd_to_my_words`, `ensure_demo_user_words`, …).