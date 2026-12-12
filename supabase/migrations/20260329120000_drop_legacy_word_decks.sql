-- Drop unused legacy deck schema (superseded by pool_words + user_words).
-- Safe to re-run. Does not touch profiles, pool_words, user_words, or practice tables.

drop table if exists public.words cascade;

drop table if exists public.word_decks cascade;