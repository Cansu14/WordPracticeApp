-- Starter library for new users: Conjunctions / Travel / Art (20 B1–B2 words each).
-- Pool inserts are manual EN→TR so Add Word does not hit Translate API for these terms.
-- Idempotent: safe to re-run.

-- ── Pool: Conjunctions (Bağlaçlar) ──────────────────────────────────────────
insert into public.pool_words (term, translation)
select v.term, v.translation
from (
  values
    ('although', 'her ne kadar'),
    ('however', 'ancak'),
    ('therefore', 'bu yüzden'),
    ('moreover', 'ayrıca'),
    ('nevertheless', 'yine de'),
    ('meanwhile', 'bu sırada'),
    ('otherwise', 'aksi takdirde'),
    ('whereas', 'oysa'),
    ('furthermore', 'dahası'),
    ('consequently', 'sonuç olarak'),
    ('unless', 'olmadıkça'),
    ('whether', 'olup olmadığı'),
    ('despite', 'rağmen'),
    ('besides', 'dışında'),
    ('thus', 'böylece'),
    ('hence', 'dolayısıyla'),
    ('instead', 'bunun yerine'),
    ('even though', 'olsa bile'),
    ('as long as', 'olduğu sürece'),
    ('in addition', 'ek olarak')
) as v(term, translation)
where not exists (
  select 1 from public.pool_words pw where lower(trim(pw.term)) = lower(trim(v.term))
);

-- ── Pool: Travel ────────────────────────────────────────────────────────────
insert into public.pool_words (term, translation)
select v.term, v.translation
from (
  values
    ('airport', 'havaalanı'),
    ('passport', 'pasaport'),
    ('luggage', 'bagaj'),
    ('boarding', 'biniş'),
    ('departure', 'kalkış'),
    ('arrival', 'varış'),
    ('delay', 'gecikme'),
    ('reservation', 'rezervasyon'),
    ('itinerary', 'seyahat planı'),
    ('destination', 'varış noktası'),
    ('accommodation', 'konaklama'),
    ('sightseeing', 'gezme turu'),
    ('customs', 'gümrük'),
    ('terminal', 'terminal'),
    ('layover', 'aktarma'),
    ('souvenir', 'hatıra'),
    ('currency', 'para birimi'),
    ('check-in', 'check-in'),
    ('jet lag', 'saat farkı yorgunluğu'),
    ('scenery', 'manzara')
) as v(term, translation)
where not exists (
  select 1 from public.pool_words pw where lower(trim(pw.term)) = lower(trim(v.term))
);

-- ── Pool: Art (Sanat) ───────────────────────────────────────────────────────
insert into public.pool_words (term, translation)
select v.term, v.translation
from (
  values
    ('exhibition', 'sergi'),
    ('sculpture', 'heykel'),
    ('gallery', 'galeri'),
    ('canvas', 'tuval'),
    ('masterpiece', 'başyapıt'),
    ('portrait', 'portre'),
    ('sketch', 'eskiz'),
    ('landscape', 'manzara resmi'),
    ('abstract', 'soyut'),
    ('curator', 'küratör'),
    ('palette', 'palet'),
    ('watercolor', 'suluboya'),
    ('composition', 'kompozisyon'),
    ('perspective', 'perspektif'),
    ('mural', 'duvar resmi'),
    ('pottery', 'çömlekçilik'),
    ('ceramics', 'seramik'),
    ('artwork', 'sanat eseri'),
    ('studio', 'stüdyo'),
    ('craft', 'zanaat')
) as v(term, translation)
where not exists (
  select 1 from public.pool_words pw where lower(trim(pw.term)) = lower(trim(v.term))
);

-- ── Seed helper: 3 categories + 60 words for one user ───────────────────────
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

-- Only callable from handle_new_user / ensure_demo_user_words (same owner).
revoke all on function public.seed_starter_library_for_user(uuid) from public;
revoke all on function public.seed_starter_library_for_user(uuid) from authenticated;
revoke all on function public.seed_starter_library_for_user(uuid) from anon;

-- App cold-start path (Home / Words / Practice). Uses auth.uid() only.
create or replace function public.ensure_demo_user_words()
returns void
language plpgsql
security definer
set search_path = public
as $$
declare
  v_uid uuid := auth.uid();
begin
  if v_uid is null then
    return;
  end if;
  perform public.seed_starter_library_for_user(v_uid);
end;
$$;

grant execute on function public.ensure_demo_user_words() to authenticated;

-- Seed at signup (new auth user).
create or replace function public.handle_new_user()
returns trigger
language plpgsql
security definer
set search_path = public
as $$
begin
  insert into public.profiles (id, display_name)
  values (new.id, split_part(new.email, '@', 1))
  on conflict (id) do nothing;

  perform public.seed_starter_library_for_user(new.id);
  return new;
end;
$$;
