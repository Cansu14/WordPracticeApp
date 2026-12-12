# Resolve word translation (Google only)

`Apple` gibi pool’da olmayan kelimeler **Edge Function** üzerinden Google Cloud Translation ile çevrilir. Function deploy edilmemişse URL **404** döner ve uygulama “Çeviri bulunamadı” gösterir.

**Şu an prod:** `POST …/functions/v1/resolve-word-translation` → **404** (deploy gerekli). `hello` gibi pool’da olan kelimeler Edge olmadan da çalışır.

## Önkoşullar

1. Supabase SQL: `supabase/migrations/20260328120000_add_word_auto_translation.sql` çalıştırılmış olmalı.
2. Supabase → **Edge Functions → Secrets**: `GOOGLE_TRANSLATE_API_KEY` (GCP Translation API key). İsim tam bu olmalı; **Project Settings → API** anon key ile karıştırma.
3. Google Cloud Console → **APIs & Services → Library** → **Cloud Translation API** → **Enable** (key tek başına yetmez).
4. API key → **Application restrictions: None** (Edge sunucudan çağırır; HTTP referrer / Android kısıtı Google çağrısını kırar). **API restrictions:** sadece Cloud Translation API.

## Deploy (CLI) — önerilen

Terminalde (benim tarafımdan login yapılamıyor; sen bir kez giriş yap):

```bash
cd /Users/cansuakkaya/AndroidStudioProjects/WordPracticeApp
npx supabase@latest login
npx supabase@latest functions deploy resolve-word-translation --project-ref vulxnijytooqcprlxoju
```

Global CLI istersen: `npm install -g supabase` sonra aynı `deploy` komutu. `supabase/config.toml` projeyi `vulxnijytooqcprlxoju` ile eşler.

## Deploy (Dashboard)

CLI yoksa:

1. Supabase Dashboard → proje **vulxnijytooqcprlxoju** → **Edge Functions** → **Deploy a new function** (veya mevcut function’ı düzenle).
2. İsim: **`resolve-word-translation`** (uygulama bu slug’ı çağırır).
3. Gövde: repo’daki `supabase/functions/resolve-word-translation/index.ts` dosyasının tamamını yapıştır.
4. **JWT doğrulama açık** kalsın (`verify_jwt` — anon + kullanıcı JWT’si gerekir).
5. **Secrets** sekmesinde `GOOGLE_TRANSLATE_API_KEY` ekle/yenile → function’ı yeniden deploy et.

## Doğrulama

Giriş yapmış kullanıcının JWT’si ile (anon key + Authorization header):

```bash
curl -s -X POST \
  "https://vulxnijytooqcprlxoju.supabase.co/functions/v1/resolve-word-translation" \
  -H "Authorization: Bearer YOUR_USER_JWT" \
  -H "apikey: YOUR_SUPABASE_ANON_KEY" \
  -H "Content-Type: application/json" \
  -d '{"term":"Apple"}'
```

Beklenen: `{"status":"resolved","translation":"...","pool_word_id":"..."}`

404 ise function deploy edilmemiştir.