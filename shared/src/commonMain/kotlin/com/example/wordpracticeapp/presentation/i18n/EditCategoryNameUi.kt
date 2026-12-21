package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoryNameError

fun UiStrings.editCategoryNameErrorMessage(error: EditCategoryNameError): String = when (error) {
    EditCategoryNameError.Empty -> editCategoriesEditCategoryErrorEmpty
    EditCategoryNameError.Duplicate -> editCategoriesEditCategoryErrorDuplicate
    EditCategoryNameError.SaveFailed -> editCategoriesEditCategoryErrorSave
}
