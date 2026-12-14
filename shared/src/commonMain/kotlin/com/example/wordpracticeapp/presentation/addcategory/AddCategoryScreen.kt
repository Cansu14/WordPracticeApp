package com.example.wordpracticeapp.presentation.addcategory

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryEffect
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryIntent
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryStatus
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryViewModel
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

private const val ADD_CATEGORY_SCRIM_ENTER_MS = 320
private const val ADD_CATEGORY_SCRIM_EXIT_MS = 240
private const val ADD_CATEGORY_SHEET_ENTER_MS = 420
private const val ADD_CATEGORY_SHEET_EXIT_MS = 320
internal const val ADD_CATEGORY_SHEET_EXIT_HOLD_MS = 360L

@Composable
fun AddCategorySheet(
    visible: Boolean,
    hostKey: String,
    onDismiss: () -> Unit,
    onCategoryCreated: (UserCategoryWithWordCount) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AddCategoryViewModel = koinViewModel(key = hostKey),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var cachedStatus by remember { mutableStateOf<AddCategoryStatus?>(null) }
    when (val status = state.status) {
        is AddCategoryStatus.Form,
        AddCategoryStatus.Loading,
        -> cachedStatus = status
    }
    val activeStatus = cachedStatus ?: return
    val saving = (activeStatus as? AddCategoryStatus.Form)?.saving == true

    LaunchedEffect(visible) {
        if (visible) {
            viewModel.sendIntent(AddCategoryIntent.Opened)
        } else {
            delay(ADD_CATEGORY_SHEET_EXIT_HOLD_MS)
            cachedStatus = null
        }
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                AddCategoryEffect.Dismiss -> onDismiss()
                is AddCategoryEffect.Created -> onCategoryCreated(effect.category)
            }
        }
    }

    val colors = WordPracticeTheme.colors
    val sheetShape = RoundedCornerShape(
        topStart = WordPracticeRadii.xl,
        topEnd = WordPracticeRadii.xl,
    )

    Box(modifier = modifier.fillMaxSize()) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(durationMillis = ADD_CATEGORY_SCRIM_ENTER_MS)),
            exit = fadeOut(tween(durationMillis = ADD_CATEGORY_SCRIM_EXIT_MS)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colors.sheetScrim)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        enabled = !saving,
                        role = Role.Button,
                        onClick = { viewModel.sendIntent(AddCategoryIntent.CancelClicked) },
                    ),
            )
        }
        AnimatedVisibility(
            visible = visible,
            enter = slideInVertically(
                initialOffsetY = { fullHeight -> fullHeight },
                animationSpec = tween(
                    durationMillis = ADD_CATEGORY_SHEET_ENTER_MS,
                    easing = FastOutSlowInEasing,
                ),
            ),
            exit = slideOutVertically(
                targetOffsetY = { fullHeight -> fullHeight },
                animationSpec = tween(
                    durationMillis = ADD_CATEGORY_SHEET_EXIT_MS,
                    easing = FastOutSlowInEasing,
                ),
            ),
            modifier = Modifier.align(Alignment.BottomCenter),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {},
                    ),
            ) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clip(sheetShape)
                        .background(colors.surface),
                )
                when (activeStatus) {
                    AddCategoryStatus.Loading -> AddCategoryLoading()
                    is AddCategoryStatus.Form -> AddCategoryContent(
                        nameInput = activeStatus.nameInput,
                        saving = activeStatus.saving,
                        saveError = activeStatus.saveError,
                        onNameChange = { viewModel.sendIntent(AddCategoryIntent.NameChanged(it)) },
                        onSaveClick = { viewModel.sendIntent(AddCategoryIntent.SaveClicked) },
                        onCancelClick = { viewModel.sendIntent(AddCategoryIntent.CancelClicked) },
                    )
                }
            }
        }
    }
}