-- Practice session stats for Home daily goal + Profile correct/wrong totals.
-- Idempotent: safe to re-run.
-- App writes rows via PostgREST insert (not complete_practice_session RPC).

alter table public.practice_sessions
  add column if not exists challenge_mode text;

alter table public.practice_sessions
  add column if not exists correct_count integer not null default 0;

alter table public.practice_sessions
  add column if not exists wrong_count integer not null default 0;

alter table public.practice_sessions
  add column if not exists not_answered_count integer not null default 0;

alter table public.practice_sessions
  add column if not exists cards_practiced integer not null default 0;

-- Legacy RPC unused by the app (direct inserts). Drop if present from earlier runs.
drop function if exists public.complete_practice_session();
drop function if exists public.complete_practice_session(text, integer, integer, integer, integer);
