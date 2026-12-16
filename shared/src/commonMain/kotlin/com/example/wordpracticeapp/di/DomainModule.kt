package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.domain.appearance.GetAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.appearance.SaveAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.auth.HasActiveSessionUseCaseImpl
import com.example.wordpracticeapp.domain.auth.SignInUseCaseImpl
import com.example.wordpracticeapp.domain.auth.SignOutUseCaseImpl
import com.example.wordpracticeapp.domain.auth.SignUpUseCaseImpl
import com.example.wordpracticeapp.domain.profile.GetProfileSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.home.DeleteUserWordUseCaseImpl
import com.example.wordpracticeapp.domain.home.EnsureDemoPreviewUseCaseImpl
import com.example.wordpracticeapp.domain.home.GetHomeSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.home.ToggleTodayWotdUseCaseImpl
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.editcategories.CreateUserCategoryUseCaseImpl
import com.example.wordpracticeapp.domain.editcategories.DeleteUserCategoryUseCaseImpl
import com.example.wordpracticeapp.domain.editcategories.LoadEditCategoriesUseCaseImpl
import com.example.wordpracticeapp.domain.setcategory.ListUserCategoriesUseCaseImpl
import com.example.wordpracticeapp.domain.setcategory.UpdateWordCategoryUseCaseImpl
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
import com.example.wordpracticeapp.domain.addword.CreateUserWordUseCaseImpl
import com.example.wordpracticeapp.domain.addword.ResolveWordTranslationUseCaseImpl
import com.example.wordpracticeapp.domain.practice.ClearPendingPracticeSessionLaunchUseCaseImpl
import com.example.wordpracticeapp.domain.practice.GetPendingPracticeSessionLaunchUseCaseImpl
import com.example.wordpracticeapp.domain.practice.GetPracticeSessionConfigUseCaseImpl
import com.example.wordpracticeapp.domain.practice.SavePendingPracticeSessionLaunchUseCaseImpl
import com.example.wordpracticeapp.domain.practice.SavePracticeSessionConfigUseCaseImpl
import com.example.wordpracticeapp.domain.words.GetLibraryCategoriesUseCaseImpl
import com.example.wordpracticeapp.domain.words.GetWordsLibraryUseCaseImpl
import com.example.wordpracticeapp.domain.language.SaveUiLanguageUseCaseImpl
import org.koin.dsl.module

val domainModule = module {
    factory { GetAppearanceUseCaseImpl(get()) }
    factory { SaveAppearanceUseCaseImpl(get()) }
    factory { GetUiLanguageUseCaseImpl(get()) }
    factory { SaveUiLanguageUseCaseImpl(get()) }
    factory { HasActiveSessionUseCaseImpl(get()) }
    factory { SignInUseCaseImpl(get()) }
    factory { SignOutUseCaseImpl(get()) }
    factory { SignUpUseCaseImpl(get(), get()) }
    factory { GetProfileSummaryUseCaseImpl(get()) }
    factory { EnsureDemoPreviewUseCaseImpl(get()) }
    factory { GetHomeSummaryUseCaseImpl(get()) }
    factory { ToggleTodayWotdUseCaseImpl(get()) }
    factory { DeleteUserWordUseCaseImpl(get()) }
    factory { ListUserCategoriesUseCaseImpl(get()) }
    factory { LoadEditCategoriesUseCaseImpl(get()) }
    factory { CreateUserCategoryUseCaseImpl(get()) }
    factory { DeleteUserCategoryUseCaseImpl(get()) }
    factory { UpdateWordCategoryUseCaseImpl(get()) }
    factory { GetLibraryCategoriesUseCaseImpl(get()) }
    factory { GetWordsLibraryUseCaseImpl(get()) }
    factory { CreateUserWordUseCaseImpl(get()) }
    factory { ResolveWordTranslationUseCaseImpl(get()) }
    factory { ObserveUserWordsChangesUseCaseImpl(get()) }
    factory { NotifyUserWordsChangedUseCaseImpl(get()) }
    factory { GetPracticeSessionConfigUseCaseImpl(get()) }
    factory { SavePracticeSessionConfigUseCaseImpl(get()) }
    factory { GetPendingPracticeSessionLaunchUseCaseImpl(get()) }
    factory { SavePendingPracticeSessionLaunchUseCaseImpl(get()) }
    factory { ClearPendingPracticeSessionLaunchUseCaseImpl(get()) }
}