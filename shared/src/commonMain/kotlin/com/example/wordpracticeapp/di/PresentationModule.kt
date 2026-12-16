package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.presentation.home.viewmodel.HomeReducer
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeViewModel
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginReducer
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginViewModel
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterReducer
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterViewModel
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryReducer
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryViewModel
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryLaunch
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryReducer
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryViewModel
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordReducer
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordViewModel
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoriesReducer
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoriesViewModel
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileReducer
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileViewModel
import com.example.wordpracticeapp.presentation.filtercards.viewmodel.FilterCardsReducer
import com.example.wordpracticeapp.presentation.filtercards.viewmodel.FilterCardsViewModel
import com.example.wordpracticeapp.presentation.practice.session.viewmodel.PracticeSessionReducer
import com.example.wordpracticeapp.presentation.practice.session.viewmodel.PracticeSessionViewModel
import com.example.wordpracticeapp.presentation.practice.viewmodel.PracticeReducer
import com.example.wordpracticeapp.presentation.practice.viewmodel.PracticeViewModel
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsReducer
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsViewModel
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootReducer
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    factory { AppRootReducer() }
    viewModel {
        AppRootViewModel(
            getAppearance = get(),
            saveAppearance = get(),
            hasActiveSession = get(),
            getUiLanguage = get(),
            saveUiLanguage = get(),
            reducer = get(),
        )
    }
    factory { ProfileReducer() }
    viewModel {
        ProfileViewModel(
            getProfileSummary = get(),
            signOut = get(),
            observeUserWordsChanges = get(),
            reducer = get(),
        )
    }
    factory { HomeReducer() }
    viewModel {
        HomeViewModel(
            ensureDemoPreview = get(),
            getHomeSummary = get(),
            toggleTodayWotd = get(),
            deleteUserWord = get(),
            observeUserWordsChanges = get(),
            notifyUserWordsChanged = get(),
            reducer = get(),
        )
    }
    factory { AddCategoryReducer() }
    viewModel {
        AddCategoryViewModel(
            createUserCategory = get(),
            notifyUserWordsChanged = get(),
            reducer = get(),
        )
    }
    factory { AddWordReducer() }
    viewModel {
        AddWordViewModel(
            listUserCategories = get(),
            resolveWordTranslation = get(),
            createUserWord = get(),
            notifyUserWordsChanged = get(),
            reducer = get(),
        )
    }
    factory { EditCategoriesReducer() }
    viewModel {
        EditCategoriesViewModel(
            loadEditCategories = get(),
            deleteUserCategory = get(),
            notifyUserWordsChanged = get(),
            reducer = get(),
        )
    }
    factory { PracticeReducer() }
    viewModel {
        PracticeViewModel(
            ensureDemoPreview = get(),
            getLibraryCategories = get(),
            observeUserWordsChanges = get(),
            getPracticeSessionConfig = get(),
            savePendingPracticeSessionLaunch = get(),
            reducer = get(),
        )
    }
    factory { FilterCardsReducer() }
    viewModel {
        FilterCardsViewModel(
            getPracticeSessionConfig = get(),
            savePracticeSessionConfig = get(),
            reducer = get(),
        )
    }
    factory { PracticeSessionReducer() }
    viewModel {
        PracticeSessionViewModel(
            getPendingPracticeSessionLaunch = get(),
            clearPendingPracticeSessionLaunch = get(),
            reducer = get(),
        )
    }
    factory { WordsReducer() }
    viewModel {
        WordsViewModel(
            ensureDemoPreview = get(),
            getWordsLibrary = get(),
            deleteUserWord = get(),
            observeUserWordsChanges = get(),
            notifyUserWordsChanged = get(),
            reducer = get(),
        )
    }
    factory { SetCategoryReducer() }
    viewModel { (launch: SetCategoryLaunch) ->
        SetCategoryViewModel(
            launch = launch,
            listCategories = get(),
            updateWordCategory = get(),
            notifyUserWordsChanged = get(),
            reducer = get(),
        )
    }
    factory { LoginReducer() }
    viewModel {
        LoginViewModel(
            signIn = get(),
            reducer = get(),
        )
    }
    factory { RegisterReducer() }
    viewModel {
        RegisterViewModel(
            signUp = get(),
            reducer = get(),
        )
    }
}