-- Demo categories + ensure_demo_user_words (tops up to 10 user_words from pool).
-- Safe to re-run (create or replace + idempotent inserts).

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
  v_cat_travel uuid;
  v_cat_work uuid;
  v_cat_nature uuid;
  v_pool record;
  v_demo_target int := 10;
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
  select id into v_cat_travel from public.user_categories where user_id = v_uid and name = 'Travel';
  select id into v_cat_work from public.user_categories where user_id = v_uid and name = 'Work';
  select id into v_cat_nature from public.user_categories where user_id = v_uid and name = 'Nature';

  for v_pool in
      select pw.id, pw.term, pw.translation
      from public.pool_words pw
      order by pw.created_at asc, pw.id asc
      limit 20
    loop
      select count(*)::int into v_word_count
      from public.user_words
      where user_id = v_uid;

      exit when v_word_count >= v_demo_target;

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
          when 'fluent' then v_cat_personality
          when 'travel' then v_cat_travel
          when 'journey' then v_cat_travel
          when 'coffee' then v_cat_work
          when 'focus' then v_cat_work
          when 'curious' then v_cat_personality
          when 'polite' then v_cat_communication
          when 'forest' then v_cat_nature
          when 'hello' then v_cat_communication
          else null
        end
      );
    end loop;

  update public.user_words uw
  set category_id = v_cat_time
  where uw.user_id = v_uid
    and uw.category_id is null
    and uw.term in ('world', 'memory');

  update public.user_words uw
  set category_id = v_cat_personality
  where uw.user_id = v_uid
    and uw.category_id is null
    and uw.term in ('practice', 'fluent', 'curious');

  update public.user_words uw
  set category_id = v_cat_communication
  where uw.user_id = v_uid
    and uw.category_id is null
    and uw.term in ('dictionary', 'polite', 'hello');

  update public.user_words uw
  set category_id = v_cat_travel
  where uw.user_id = v_uid
    and uw.category_id is null
    and uw.term in ('travel', 'journey');

  update public.user_words uw
  set category_id = v_cat_work
  where uw.user_id = v_uid
    and uw.category_id is null
    and uw.term in ('coffee', 'focus');

  update public.user_words uw
  set category_id = v_cat_nature
  where uw.user_id = v_uid
    and uw.category_id is null
    and uw.term = 'forest';
end;
$$;

grant execute on function public.ensure_demo_user_words() to authenticated;