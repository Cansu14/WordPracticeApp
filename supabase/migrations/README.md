# Supabase migrations

Run via **Supabase Dashboard → SQL Editor**. Keep **only these two files** in the repo; do not re-run old saved queries that duplicate them.

| Order | File | Run when |
|-------|------|----------|
| 1 | `20260310120000_initial_word_practice_schema.sql` | **Once** — profiles, auth trigger, legacy `word_decks` / `words`. Skip if `profiles` already exists (or only run the trigger/policies you still need). |
| 2 | `20260320140000_home_repair_idempotent.sql` | **Once** (safe to re-run) — pool, WOTD, user words, RPCs, RLS, seed |

## Removed (do not use)

`20260320130000_home_pool_user_words_practice.sql` was deleted from the repo. It is fully replaced by `20260320140000_home_repair_idempotent.sql` (idempotent). Delete any saved SQL Editor snippet that was copied from the old file.

## Your Supabase project

If you already ran the old home migration partially (`pool_words already exists`):

- **Do not** run `20260310120000` again unless profiles never existed.
- **Only** run `20260320140000_home_repair_idempotent.sql` once now.

After SQL changes, wait a few seconds so PostgREST reloads RPCs (`get_home_summary`, `add_today_wotd_to_my_words`, …).