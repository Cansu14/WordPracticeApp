-- Starter folder names: Bağlaçlar → Conjunctions, Sanat → Art (Travel stays).

-- Existing users who already got the Turkish starter folders.
update public.user_categories
set name = 'Conjunctions'
where name = 'Bağlaçlar';

update public.user_categories
set name = 'Art'
where name = 'Sanat';

create or replace function public.seed_starter_library_for_user(p_uid uuid)
returns void
language plpgsql
security definer
set search_path = public
as $$
begin
  if p_uid is null then
    return;
  end if;

  insert into public.user_categories (user_id, name)
  select p_uid, v.name
  from (
    values
      ('Conjunctions'),
      ('Travel'),
      ('Art')
  ) as v(name)
  on conflict (user_id, name) do nothing;

  insert into public.user_words (
    user_id,
    term,
    translation,
    source_pool_word_id,
    category_id
  )
  select
    p_uid,
    pw.term,
    pw.translation,
    pw.id,
    uc.id
  from (
    values
      -- Conjunctions
      ('although', 'Conjunctions'),
      ('however', 'Conjunctions'),
      ('therefore', 'Conjunctions'),
      ('moreover', 'Conjunctions'),
      ('nevertheless', 'Conjunctions'),
      ('meanwhile', 'Conjunctions'),
      ('otherwise', 'Conjunctions'),
      ('whereas', 'Conjunctions'),
      ('furthermore', 'Conjunctions'),
      ('consequently', 'Conjunctions'),
      ('unless', 'Conjunctions'),
      ('whether', 'Conjunctions'),
      ('despite', 'Conjunctions'),
      ('besides', 'Conjunctions'),
      ('thus', 'Conjunctions'),
      ('hence', 'Conjunctions'),
      ('instead', 'Conjunctions'),
      ('even though', 'Conjunctions'),
      ('as long as', 'Conjunctions'),
      ('in addition', 'Conjunctions'),
      -- Travel
      ('airport', 'Travel'),
      ('passport', 'Travel'),
      ('luggage', 'Travel'),
      ('boarding', 'Travel'),
      ('departure', 'Travel'),
      ('arrival', 'Travel'),
      ('delay', 'Travel'),
      ('reservation', 'Travel'),
      ('itinerary', 'Travel'),
      ('destination', 'Travel'),
      ('accommodation', 'Travel'),
      ('sightseeing', 'Travel'),
      ('customs', 'Travel'),
      ('terminal', 'Travel'),
      ('layover', 'Travel'),
      ('souvenir', 'Travel'),
      ('currency', 'Travel'),
      ('check-in', 'Travel'),
      ('jet lag', 'Travel'),
      ('scenery', 'Travel'),
      -- Art
      ('exhibition', 'Art'),
      ('sculpture', 'Art'),
      ('gallery', 'Art'),
      ('canvas', 'Art'),
      ('masterpiece', 'Art'),
      ('portrait', 'Art'),
      ('sketch', 'Art'),
      ('landscape', 'Art'),
      ('abstract', 'Art'),
      ('curator', 'Art'),
      ('palette', 'Art'),
      ('watercolor', 'Art'),
      ('composition', 'Art'),
      ('perspective', 'Art'),
      ('mural', 'Art'),
      ('pottery', 'Art'),
      ('ceramics', 'Art'),
      ('artwork', 'Art'),
      ('studio', 'Art'),
      ('craft', 'Art')
  ) as m(term, cat_name)
  inner join public.pool_words pw
    on lower(trim(pw.term)) = lower(trim(m.term))
  inner join public.user_categories uc
    on uc.user_id = p_uid
   and uc.name = m.cat_name
  where not exists (
    select 1
    from public.user_words uw
    where uw.user_id = p_uid
      and (
        uw.source_pool_word_id = pw.id
        or lower(trim(uw.term)) = lower(trim(pw.term))
      )
  );
end;
$$;

revoke all on function public.seed_starter_library_for_user(uuid) from public;
revoke all on function public.seed_starter_library_for_user(uuid) from authenticated;
revoke all on function public.seed_starter_library_for_user(uuid) from anon;
