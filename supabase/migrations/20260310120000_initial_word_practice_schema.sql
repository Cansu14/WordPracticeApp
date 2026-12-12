-- WordPracticeApp — initial schema (run once in Supabase SQL Editor)
-- Safe to skip if you already see "relation profiles already exists".
-- Legacy word_decks / words below are dropped by migration 20260329120000_drop_legacy_word_decks.sql.

-- Profiles (1:1 with auth.users)
create table if not exists public.profiles (
  id uuid primary key references auth.users (id) on delete cascade,
  display_name text,
  ui_language text not null default 'en',
  created_at timestamptz not null default now()
);

alter table public.profiles enable row level security;

create policy "profiles_select_own"
  on public.profiles for select
  using (auth.uid() = id);

create policy "profiles_insert_own"
  on public.profiles for insert
  with check (auth.uid() = id);

create policy "profiles_update_own"
  on public.profiles for update
  using (auth.uid() = id);

create or replace function public.handle_new_user()
returns trigger
language plpgsql
security definer
set search_path = public
as $$
begin
  insert into public.profiles (id, display_name)
  values (new.id, split_part(new.email, '@', 1));
  return new;
end;
$$;

create trigger on_auth_user_created
  after insert on auth.users
  for each row execute function public.handle_new_user();

-- Word decks
create table public.word_decks (
  id uuid primary key default gen_random_uuid(),
  owner_id uuid references auth.users (id) on delete set null,
  title text not null,
  source_language text not null default 'en',
  target_language text not null default 'tr',
  is_public boolean not null default false,
  created_at timestamptz not null default now()
);

alter table public.word_decks enable row level security;

create policy "decks_read_public_or_own"
  on public.word_decks for select
  using (is_public or owner_id = auth.uid());

create policy "decks_insert_own"
  on public.word_decks for insert
  with check (owner_id = auth.uid());

create policy "decks_update_own"
  on public.word_decks for update
  using (owner_id = auth.uid());

create policy "decks_delete_own"
  on public.word_decks for delete
  using (owner_id = auth.uid());

-- Words in a deck
create table public.words (
  id uuid primary key default gen_random_uuid(),
  deck_id uuid not null references public.word_decks (id) on delete cascade,
  term text not null,
  definition text not null,
  example_sentence text,
  sort_order int not null default 0,
  created_at timestamptz not null default now()
);

alter table public.words enable row level security;

create policy "words_read_if_deck_visible"
  on public.words for select
  using (
    exists (
      select 1 from public.word_decks d
      where d.id = words.deck_id
        and (d.is_public or d.owner_id = auth.uid())
    )
  );

create policy "words_write_if_deck_own"
  on public.words for all
  using (
    exists (
      select 1 from public.word_decks d
      where d.id = words.deck_id and d.owner_id = auth.uid()
    )
  );