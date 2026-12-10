-- More demo categories for Set Category chip scroll testing. Re-run safe.

create or replace function public.ensure_demo_user_words()
returns void
language plpgsql
security invoker
set search_path = public
as $$
declare
  v_uid uuid := auth.uid();
  v_word_count int;
  v_cat_time uuid;
  v_cat_personality uuid;
  v_cat_communication uuid;
  v_pool record;
begin
  if v_uid is null then
    return;
  end if;

  insert into public.user_categories (user_id, name)
  select v_uid, v.name
  from (
    values
      ('Time'),
      ('Personality'),
      ('Communication'),
      ('Travel'),
      ('Work'),
      ('Health'),
      ('Food'),
      ('Science'),
      ('Emotions'),
      ('Nature'),
      ('Technology')
  ) as v(name)
  on conflict (user_id, name) do nothing;

  select id into v_cat_time from public.user_categories where user_id = v_uid and name = 'Time';
  select id into v_cat_personality from public.user_categories where user_id = v_uid and name = 'Personality';
  select id into v_cat_communication from public.user_categories where user_id = v_uid and name = 'Communication';

  select count(*)::int into v_word_count
  from public.user_words
  where user_id = v_uid;

  if v_word_count < 5 then
    for v_pool in
      select pw.id, pw.term, pw.translation
      from public.pool_words pw
      order by pw.created_at asc, pw.id asc
      limit 8
    loop
      exit when (select count(*) from public.user_words where user_id = v_uid) >= 5;

      if exists (
        select 1
        from public.user_words uw
        where uw.user_id = v_uid
          and (
            uw.source_pool_word_id = v_pool.id
            or (uw.term = v_pool.term and uw.translation = v_pool.translation)
          )
      ) then
        continue;
      end if;

      insert into public.user_words (
        user_id,
        term,
        translation,
        source_pool_word_id,
        category_id
      )
      values (
        v_uid,
        v_pool.term,
        v_pool.translation,
        v_pool.id,
        case v_pool.term
          when 'world' then v_cat_time
          when 'memory' then v_cat_time
          when 'practice' then v_cat_personality
          when 'dictionary' then v_cat_communication
          else null
        end
      );
    end loop;
  end if;

  update public.user_words uw
  set category_id = v_cat_time
  where uw.user_id = v_uid
    and uw.category_id is null
    and uw.term in ('world', 'memory');

  update public.user_words uw
  set category_id = v_cat_personality
  where uw.user_id = v_uid
    and uw.category_id is null
    and uw.term = 'practice';

  update public.user_words uw
  set category_id = v_cat_communication
  where uw.user_id = v_uid
    and uw.category_id is null
    and uw.term = 'dictionary';
end;
$$;

grant execute on function public.ensure_demo_user_words() to authenticated;