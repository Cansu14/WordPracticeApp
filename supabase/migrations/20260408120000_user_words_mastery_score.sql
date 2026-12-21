-- Per-word practice mastery (0–100). Correct: +1 at/below 75, +0.5 above 75; wrong: −1.
-- UI shows floor(mastery_score) as integer percent.

alter table public.user_words
  add column if not exists mastery_score numeric(5, 1) not null default 0;

alter table public.user_words
  drop constraint if exists user_words_mastery_score_range;

alter table public.user_words
  add constraint user_words_mastery_score_range
  check (mastery_score >= 0 and mastery_score <= 100);

comment on column public.user_words.mastery_score is
  'Practice mastery 0–100; +1 correct when score ≤ 75, +0.5 when > 75, −1 wrong; display floor.';

create or replace function public.apply_user_word_mastery_grades(p_grades jsonb)
returns void
language plpgsql
security invoker
set search_path = public
as $$
declare
  v_uid uuid := auth.uid();
  v_item jsonb;
  v_word_id uuid;
  v_correct boolean;
  v_current numeric(5, 1);
  v_next numeric(5, 1);
begin
  if v_uid is null then
    raise exception 'not authenticated';
  end if;

  if p_grades is null or jsonb_typeof(p_grades) <> 'array' then
    return;
  end if;

  for v_item in select value from jsonb_array_elements(p_grades) as t(value)
  loop
    begin
      v_word_id := (v_item ->> 'word_id')::uuid;
    exception
      when others then
        continue;
    end;

    v_correct := coalesce((v_item ->> 'correct')::boolean, false);

    select uw.mastery_score
      into v_current
    from public.user_words uw
    where uw.id = v_word_id
      and uw.user_id = v_uid
    for update;

    if not found then
      continue;
    end if;

    if v_correct then
      if v_current > 75 then
        v_next := least(100::numeric, v_current + 0.5);
      else
        v_next := least(100::numeric, v_current + 1);
      end if;
    else
      v_next := greatest(0::numeric, v_current - 1);
    end if;

    update public.user_words
    set mastery_score = v_next
    where id = v_word_id
      and user_id = v_uid;
  end loop;
end;
$$;

grant execute on function public.apply_user_word_mastery_grades(jsonb) to authenticated;

-- Home recent words include mastery for card ring.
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
        'note', uw.note,
        'mastery_score', uw.mastery_score,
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
    limit 5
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
