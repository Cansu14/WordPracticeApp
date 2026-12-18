-- Split Check (profile correct/wrong) from Finish (Home today's practice count).
-- rows with counts_for_daily = false store graded Check results for Profile totals.
-- rows with counts_for_daily = true count toward Home daily practice.

alter table public.practice_sessions
  add column if not exists counts_for_daily boolean not null default true;

-- Ensure legacy complete_practice_session RPC is gone (app uses inserts).
drop function if exists public.complete_practice_session();
drop function if exists public.complete_practice_session(text, integer, integer, integer, integer);

create or replace function public.get_home_summary()
returns jsonb
language plpgsql
security invoker
set search_path = public
as $$
declare
  v_uid uuid := auth.uid();
  v_today date := public.utc_practice_date(now());
  v_wotd public.word_of_the_day;
  v_pool public.pool_words;
  v_daily_count bigint;
  v_wotd_in_library boolean;
  v_recent jsonb;
begin
  if v_uid is null then
    raise exception 'not authenticated';
  end if;

  v_wotd := public.ensure_word_of_the_day(v_today);
  select * into v_pool from public.pool_words where id = v_wotd.pool_word_id;

  select count(*) into v_daily_count
  from public.practice_sessions ps
  where ps.user_id = v_uid
    and public.utc_practice_date(ps.completed_at) = v_today
    and coalesce(ps.counts_for_daily, true) = true;

  select exists (
    select 1
    from public.user_words uw
    where uw.user_id = v_uid
      and uw.source_pool_word_id = v_wotd.pool_word_id
  ) into v_wotd_in_library;

  select coalesce(
    jsonb_agg(
      jsonb_build_object(
        'id', uw.id,
        'term', uw.term,
        'translation', uw.translation,
        'category_id', uw.category_id,
        'category_name', uc.name,
        'source_pool_word_id', uw.source_pool_word_id,
        'created_at', uw.created_at
      )
      order by uw.created_at desc
    ),
    '[]'::jsonb
  ) into v_recent
  from (
    select *
    from public.user_words
    where user_id = v_uid
    order by created_at desc
    limit 10
  ) uw
  left join public.user_categories uc on uc.id = uw.category_id;

  return jsonb_build_object(
    'practice_date', v_today,
    'daily_practice_count', v_daily_count,
    'word_of_the_day', jsonb_build_object(
      'practice_date', v_wotd.practice_date,
      'pool_word_id', v_pool.id,
      'term', v_pool.term,
      'translation', v_pool.translation
    ),
    'wotd_in_my_words', v_wotd_in_library,
    'recently_added_words', v_recent
  );
end;
$$;

grant execute on function public.get_home_summary() to authenticated;
