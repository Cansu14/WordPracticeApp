package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.presentation.home.viewmodel.HomeReducer
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeViewModel
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginReducer
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginViewModel
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterReducer
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterViewModel
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryReducer
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryViewModel
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordLaunch
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordReducer
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordViewModel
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
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.PracticeMultipleChoiceReducer
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.PracticeMultipleChoiceViewModel
import com.example.wordpracticeapp.presentation.practicewriting.viewmodel.PracticeWritingReducer
import com.example.wordpracticeapp.presentation.practicewriting.viewmodel.PracticeWritingViewModel
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.PracticeCardOnlyReducer
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.PracticeCardOnlyViewModel
import com.example.wordpracticeapp.presentation.practiceresult.viewmodel.PracticeResultReducer
import com.example.wordpracticeapp.presentation.practiceresult.viewmodel.PracticeResultViewModel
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
            observeAuthSessionRestored = get(),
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
            observePracticeStatsChanges = get(),
            getNotificationPreferences = get(),
            setNotificationPreferences = get(),
            syncPracticeNotifications = get(),
            getHomeSummary = get(),
            getUiLanguage = get(),
            updateDisplayName = get(),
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
            observePracticeStatsChanges = get(),
            getNotificationPreferences = get(),
            syncPracticeNotifications = get(),
            getUiLanguage = get(),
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
            updateCategoryName = get(),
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
            buildPracticeDeck = get(),
            savePendingPracticeDeck = get(),
            reducer = get(),
        )
    }
    factory { PracticeMultipleChoiceReducer() }
    viewModel {
        PracticeMultipleChoiceViewModel(
            getPendingPracticeDeck = get(),
            recordPracticeAnswers = get(),
            finishPracticeSession = get(),
            reducer = get(),
        )
    }
    factory { PracticeWritingReducer() }
    viewModel {
        PracticeWritingViewModel(
            getPendingPracticeDeck = get(),
            recordPracticeAnswers = get(),
            finishPracticeSession = get(),
            reducer = get(),
        )
    }
    factory { PracticeCardOnlyReducer() }
    viewModel {
        PracticeCardOnlyViewModel(
            getPendingPracticeDeck = get(),
            finishPracticeSession = get(),
            reducer = get(),
        )
    }
    factory { PracticeResultReducer() }
    viewModel {
        PracticeResultViewModel(
            getPendingPracticeResult = get(),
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
    factory { EditWordReducer() }
    viewModel { (launch: EditWordLaunch) ->
        EditWordViewModel(
            launch = launch,
            listCategories = get(),
            updateWordCategory = get(),
            updateWordNote = get(),
            notifyUserWordsChanged = get(),
            reducer = get(),
        )
    }
    factory { LoginReducer() }
    viewModel {
        LoginViewModel(
            getUiLanguage = get(),
            signIn = get(),
            reducer = get(),
        )
    }
    factory { RegisterReducer() }
    viewModel {
        RegisterViewModel(
            getUiLanguage = get(),
            signUp = get(),
            reducer = get(),
        )
    }
}