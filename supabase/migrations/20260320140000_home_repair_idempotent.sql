-- Safe to re-run after a partial 20260320130000 apply (e.g. "pool_words already exists").
-- Creates missing tables, replaces functions, refreshes RLS policies and grants.

-- ---------------------------------------------------------------------------
-- Helpers & functions (always replace)
-- ---------------------------------------------------------------------------

create or replace function public.utc_practice_date(p_ts timestamptz default now())
returns date
language sql
stable
as $$
  select (p_ts at time zone 'utc')::date;
$$;

create table if not exists public.pool_words (
  id uuid primary key default gen_random_uuid(),
  term text not null,
  translation text not null,
  created_at timestamptz not null default now(),
  constraint pool_words_term_translation_nonempty check (
    length(trim(term)) > 0 and length(trim(translation)) > 0
  )
);

create index if not exists pool_words_created_at_idx on public.pool_words (created_at asc, id asc);

alter table public.pool_words enable row level security;

drop policy if exists "pool_words_select_authenticated" on public.pool_words;
create policy "pool_words_select_authenticated"
  on public.pool_words for select
  to authenticated
  using (true);

create or replace function public.pick_pool_word_id_for_date(p_date date)
returns uuid
language sql
stable
set search_path = public
as $$
  with ordered_pool as (
    select
      id,
      row_number() over (order by created_at asc, id asc) - 1 as idx
    from public.pool_words
  ),
  pool_stats as (
    select count(*)::bigint as cnt from public.pool_words
  )
  select o.id
  from ordered_pool o
  cross join pool_stats s
  where s.cnt > 0
    and o.idx = (abs(hashtext(p_date::text)) % s.cnt);
$$;

create table if not exists public.word_of_the_day (
  practice_date date primary key,
  pool_word_id uuid not null references public.pool_words (id) on delete restrict,
  created_at timestamptz not null default now()
);

alter table public.word_of_the_day enable row level security;

drop policy if exists "word_of_the_day_select_authenticated" on public.word_of_the_day;
create policy "word_of_the_day_select_authenticated"
  on public.word_of_the_day for select
  to authenticated
  using (true);

create or replace function public.ensure_word_of_the_day(
  p_practice_date date default null
)
returns public.word_of_the_day
language plpgsql
security definer
set search_path = public
as $$
declare
  v_date date := coalesce(p_practice_date, public.utc_practice_date(now()));
  v_row public.word_of_the_day;
  v_pool_word_id uuid;
begin
  select * into v_row
  from public.word_of_the_day
  where practice_date = v_date;

  if found then
    return v_row;
  end if;

  v_pool_word_id := public.pick_pool_word_id_for_date(v_date);
  if v_pool_word_id is null then
    raise exception 'pool_words is empty; cannot assign word of the day';
  end if;

  insert into public.word_of_the_day (practice_date, pool_word_id)
  values (v_date, v_pool_word_id)
  on conflict (practice_date) do nothing;

  select * into v_row
  from public.word_of_the_day
  where practice_date = v_date;

  return v_row;
end;
$$;

revoke all on function public.ensure_word_of_the_day(date) from public;
grant execute on function public.ensure_word_of_the_day(date) to authenticated;

create table if not exists public.user_categories (
  id uuid primary key default gen_random_uuid(),
  user_id uuid not null references auth.users (id) on delete cascade,
  name text not null,
  created_at timestamptz not null default now(),
  constraint user_categories_name_nonempty check (length(trim(name)) > 0),
  constraint user_categories_user_name_unique unique (user_id, name)
);

create index if not exists user_categories_user_id_idx on public.user_categories (user_id);

alter table public.user_categories enable row level security;

drop policy if exists "user_categories_select_own" on public.user_categories;
drop policy if exists "user_categories_insert_own" on public.user_categories;
drop policy if exists "user_categories_update_own" on public.user_categories;
drop policy if exists "user_categories_delete_own" on public.user_categories;

create policy "user_categories_select_own"
  on public.user_categories for select
  using (user_id = auth.uid());

create policy "user_categories_insert_own"
  on public.user_categories for insert
  with check (user_id = auth.uid());

create policy "user_categories_update_own"
  on public.user_categories for update
  using (user_id = auth.uid())
  with check (user_id = auth.uid());

create policy "user_categories_delete_own"
  on public.user_categories for delete
  using (user_id = auth.uid());

create table if not exists public.user_words (
  id uuid primary key default gen_random_uuid(),
  user_id uuid not null references auth.users (id) on delete cascade,
  term text not null,
  translation text not null,
  category_id uuid references public.user_categories (id) on delete set null,
  source_pool_word_id uuid references public.pool_words (id) on delete set null,
  created_at timestamptz not null default now(),
  constraint user_words_term_translation_nonempty check (
    length(trim(term)) > 0 and length(trim(translation)) > 0
  )
);

create index if not exists user_words_user_created_idx
  on public.user_words (user_id, created_at desc);

create unique index if not exists user_words_user_source_pool_unique
  on public.user_words (user_id, source_pool_word_id)
  where source_pool_word_id is not null;

alter table public.user_words enable row level security;

drop policy if exists "user_words_select_own" on public.user_words;
drop policy if exists "user_words_insert_own" on public.user_words;
drop policy if exists "user_words_update_own" on public.user_words;
drop policy if exists "user_words_delete_own" on public.user_words;

create policy "user_words_select_own"
  on public.user_words for select
  using (user_id = auth.uid());

create policy "user_words_insert_own"
  on public.user_words for insert
  with check (
    user_id = auth.uid()
    and (
      category_id is null
      or exists (
        select 1
        from public.user_categories c
        where c.id = category_id and c.user_id = auth.uid()
      )
    )
  );

create policy "user_words_update_own"
  on public.user_words for update
  using (user_id = auth.uid())
  with check (
    user_id = auth.uid()
    and (
      category_id is null
      or exists (
        select 1
        from public.user_categories c
        where c.id = category_id and c.user_id = auth.uid()
      )
    )
  );

create policy "user_words_delete_own"
  on public.user_words for delete
  using (user_id = auth.uid());

create table if not exists public.practice_sessions (
  id uuid primary key default gen_random_uuid(),
  user_id uuid not null references auth.users (id) on delete cascade,
  completed_at timestamptz not null default now()
);

create index if not exists practice_sessions_user_completed_idx
  on public.practice_sessions (user_id, completed_at desc);

alter table public.practice_sessions enable row level security;

drop policy if exists "practice_sessions_select_own" on public.practice_sessions;
drop policy if exists "practice_sessions_insert_own" on public.practice_sessions;

create policy "practice_sessions_select_own"
  on public.practice_sessions for select
  using (user_id = auth.uid());

create policy "practice_sessions_insert_own"
  on public.practice_sessions for insert
  with check (user_id = auth.uid());

create or replace function public.complete_practice_session()
returns uuid
language plpgsql
security invoker
set search_path = public
as $$
declare
  v_uid uuid := auth.uid();
  v_id uuid;
begin
  if v_uid is null then
    raise exception 'not authenticated';
  end if;

  insert into public.practice_sessions (user_id, completed_at)
  values (v_uid, now())
  returning id into v_id;

  return v_id;
end;
$$;

grant execute on function public.complete_practice_session() to authenticated;

create or replace function public.add_today_wotd_to_my_words()
returns public.user_words
language plpgsql
security invoker
set search_path = public
as $$
declare
  v_uid uuid := auth.uid();
  v_today date := public.utc_practice_date(now());
  v_wotd public.word_of_the_day;
  v_pool public.pool_words;
  v_row public.user_words;
begin
  if v_uid is null then
    raise exception 'not authenticated';
  end if;

  v_wotd := public.ensure_word_of_the_day(v_today);

  select * into v_pool from public.pool_words where id = v_wotd.pool_word_id;

  select * into v_row
  from public.user_words uw
  where uw.user_id = v_uid
    and uw.source_pool_word_id = v_pool.id;

  if found then
    return v_row;
  end if;

  insert into public.user_words (
    user_id,
    term,
    translation,
    source_pool_word_id
  )
  values (
    v_uid,
    v_pool.term,
    v_pool.translation,
    v_pool.id
  )
  returning * into v_row;

  return v_row;
end;
$$;

grant execute on function public.add_today_wotd_to_my_words() to authenticated;

create or replace function public.remove_today_wotd_from_my_words()
returns boolean
language plpgsql
security invoker
set search_path = public
as $$
declare
  v_uid uuid := auth.uid();
  v_today date := public.utc_practice_date(now());
  v_wotd public.word_of_the_day;
  v_deleted int;
begin
  if v_uid is null then
    raise exception 'not authenticated';
  end if;

  v_wotd := public.ensure_word_of_the_day(v_today);

  delete from public.user_words uw
  where uw.user_id = v_uid
    and uw.source_pool_word_id = v_wotd.pool_word_id;

  get diagnostics v_deleted = row_count;
  return v_deleted > 0;
end;
$$;

grant execute on function public.remove_today_wotd_from_my_words() to authenticated;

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
    and public.utc_practice_date(ps.completed_at) = v_today;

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

insert into public.pool_words (term, translation)
select v.term, v.translation
from (
  values
    ('hello', 'merhaba'),
    ('world', 'dünya'),
    ('practice', 'pratik'),
    ('dictionary', 'sözlük'),
    ('memory', 'hafıza'),
    ('fluent', 'akıcı'),
    ('travel', 'seyahat'),
    ('coffee', 'kahve'),
    ('journey', 'yolculuk'),
    ('focus', 'odak'),
    ('curious', 'meraklı'),
    ('polite', 'nazik'),
    ('forest', 'orman')
) as v(term, translation)
where not exists (
  select 1 from public.pool_words pw where pw.term = v.term
);