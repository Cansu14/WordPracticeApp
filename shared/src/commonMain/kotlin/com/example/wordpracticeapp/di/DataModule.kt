package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.data.appearance.LocalAppearanceRepository
import com.example.wordpracticeapp.data.auth.AuthSessionRestoredNotifierImpl
import com.example.wordpracticeapp.data.auth.SupabaseAuthRepository
import com.example.wordpracticeapp.domain.auth.AuthSessionRestoredNotifier
import com.example.wordpracticeapp.data.demo.DemoPreviewPreferences
import com.example.wordpracticeapp.data.cache.LocalUserScreenCacheRepository
import com.example.wordpracticeapp.data.cache.ScreenDataCacheStore
import com.example.wordpracticeapp.data.home.CachingHomeRepository
import com.example.wordpracticeapp.data.home.SupabaseHomeRepository
import com.example.wordpracticeapp.data.profile.CachingProfileRepository
import com.example.wordpracticeapp.data.words.CachingWordsRepository
import com.example.wordpracticeapp.domain.cache.UserScreenCacheRepository
import com.example.wordpracticeapp.data.editcategories.SupabaseEditCategoriesRepository
import com.example.wordpracticeapp.data.setcategory.SupabaseSetCategoryRepository
import com.example.wordpracticeapp.data.setnote.SupabaseSetNoteRepository
import com.example.wordpracticeapp.data.mastery.SupabaseWordMasteryRepository
import com.example.wordpracticeapp.data.library.UserWordsChangeNotifierImpl
import com.example.wordpracticeapp.data.notifications.LocalNotificationPreferencesRepository
import com.example.wordpracticeapp.data.profile.SupabaseProfileRepository
import com.example.wordpracticeapp.data.practice.InMemoryPracticeGameplayRepository
import com.example.wordpracticeapp.data.practice.LocalPracticeSetupRepository
import com.example.wordpracticeapp.data.practice.PracticeStatsChangeNotifierImpl
import com.example.wordpracticeapp.data.practice.SupabasePracticeHistoryRepository
import com.example.wordpracticeapp.data.words.SupabaseWordsRepository
import com.example.wordpracticeapp.domain.practice.PracticeGameplayRepository
import com.example.wordpracticeapp.domain.practice.PracticeHistoryRepository
import com.example.wordpracticeapp.domain.practice.PracticeSetupRepository
import com.example.wordpracticeapp.domain.practice.PracticeStatsChangeNotifier
import com.example.wordpracticeapp.domain.profile.ProfileRepository
import com.example.wordpracticeapp.domain.library.UserWordsChangeNotifier
import com.example.wordpracticeapp.data.language.LocalUiLanguageRepository
import com.example.wordpracticeapp.data.local.sessionManagerFor
import com.example.wordpracticeapp.data.remote.createWordPracticeSupabaseClient
import com.example.wordpracticeapp.domain.appearance.AppearanceRepository
import com.example.wordpracticeapp.domain.auth.AuthRepository
import com.example.wordpracticeapp.domain.home.HomeRepository
import com.example.wordpracticeapp.domain.language.UiLanguageRepository
import com.example.wordpracticeapp.domain.editcategories.EditCategoriesRepository
import com.example.wordpracticeapp.domain.notifications.NotificationPreferencesRepository
import com.example.wordpracticeapp.domain.setcategory.SetCategoryRepository
import com.example.wordpracticeapp.domain.setnote.SetNoteRepository
import com.example.wordpracticeapp.domain.mastery.WordMasteryRepository
import com.example.wordpracticeapp.domain.words.WordsRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.SessionManager
import org.koin.dsl.module

val dataModule = module {
    single<SessionManager> { sessionManagerFor(get()) }
    single<SupabaseClient> { createWordPracticeSupabaseClient(get()) }
    single<AppearanceRepository> { LocalAppearanceRepository(get()) }
    single<UiLanguageRepository> { LocalUiLanguageRepository(get()) }
    single<NotificationPreferencesRepository> { LocalNotificationPreferencesRepository(get()) }
    single<AuthRepository> { SupabaseAuthRepository(get()) }
    single<AuthSessionRestoredNotifier> { AuthSessionRestoredNotifierImpl() }
    single { ScreenDataCacheStore(get()) }
    single<UserScreenCacheRepository> { LocalUserScreenCacheRepository(get()) }
    single<HomeRepository> {
        CachingHomeRepository(
            delegate = SupabaseHomeRepository(
                client = get(),
                demoPreviewPreferences = DemoPreviewPreferences(get()),
            ),
            cache = get(),
        )
    }
    single<SetCategoryRepository> { SupabaseSetCategoryRepository(get()) }
    single<SetNoteRepository> { SupabaseSetNoteRepository(get()) }
    single<WordMasteryRepository> { SupabaseWordMasteryRepository(get()) }
    single<EditCategoriesRepository> { SupabaseEditCategoriesRepository(get()) }
    single<WordsRepository> {
        CachingWordsRepository(
            delegate = SupabaseWordsRepository(get()),
            cache = get(),
        )
    }
    single<PracticeHistoryRepository> { SupabasePracticeHistoryRepository(get()) }
    single<ProfileRepository> {
        CachingProfileRepository(
            delegate = SupabaseProfileRepository(
                client = get(),
                practiceHistoryRepository = get(),
            ),
            cache = get(),
        )
    }
    single<UserWordsChangeNotifier> { UserWordsChangeNotifierImpl(get()) }
    single<PracticeStatsChangeNotifier> { PracticeStatsChangeNotifierImpl(get()) }
    single<PracticeSetupRepository> { LocalPracticeSetupRepository(get()) }
    single<PracticeGameplayRepository> { InMemoryPracticeGameplayRepository() }
}