-- Fetch (and ensure) word of the day for a practice date — used by local notification sync.

create or replace function public.get_word_of_the_day(p_practice_date date default null)
returns jsonb
language plpgsql
security invoker
set search_path = public
as $$
declare
  v_date date := coalesce(p_practice_date, public.utc_practice_date(now()));
  v_wotd public.word_of_the_day;
  v_pool public.pool_words;
begin
  if auth.uid() is null then
    raise exception 'not authenticated';
  end if;

  v_wotd := public.ensure_word_of_the_day(v_date);
  select * into v_pool from public.pool_words where id = v_wotd.pool_word_id;

  if v_pool.id is null then
    raise exception 'pool word missing for word of the day on %', v_date;
  end if;

  return jsonb_build_object(
    'practice_date', v_wotd.practice_date,
    'pool_word_id', v_pool.id,
    'term', v_pool.term,
    'translation', v_pool.translation
  );
end;
$$;

grant execute on function public.get_word_of_the_day(date) to authenticated;
