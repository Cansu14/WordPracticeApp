-- Allow user_words without translation (user-confirmed pending resolve).
-- Pool lookup helper for clients; pool inserts remain service-role / edge only.

alter table public.user_words
  drop constraint if exists user_words_term_translation_nonempty;

alter table public.user_words
  add constraint user_words_term_nonempty check (length(trim(term)) > 0);

create unique index if not exists pool_words_term_lower_unique
  on public.pool_words (lower(trim(term)));

create or replace function public.find_pool_word_by_term(p_term text)
returns table (
  id uuid,
  term text,
  translation text
)
language sql
stable
security definer
set search_path = public
as $$
  select pw.id, pw.term, pw.translation
  from public.pool_words pw
  where lower(trim(pw.term)) = lower(trim(p_term))
  limit 1;
$$;

revoke all on function public.find_pool_word_by_term(text) from public;
grant execute on function public.find_pool_word_by_term(text) to authenticated;