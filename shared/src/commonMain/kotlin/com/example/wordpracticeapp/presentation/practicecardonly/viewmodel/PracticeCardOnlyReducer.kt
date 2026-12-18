package com.example.wordpracticeapp.presentation.practicecardonly.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

class PracticeCardOnlyReducer :
    Reducer<PracticeCardOnlyIntent, PracticeCardOnlyState, PracticeCardOnlyEffect> {
    override fun reduce(
        state: PracticeCardOnlyState,
        intent: PracticeCardOnlyIntent,
    ): Pair<PracticeCardOnlyState, PracticeCardOnlyEffect?> = when (intent) {
        PracticeCardOnlyIntent.Opened ->
            state.copy(status = PracticeCardOnlyStatus.Loading) to null

        is PracticeCardOnlyIntent.DeckLoadSucceeded ->
            deckReady(intent.deck) to null

        is PracticeCardOnlyIntent.DeckLoadFailed ->
            state.copy(status = PracticeCardOnlyStatus.Error(intent.error)) to null

        is PracticeCardOnlyIntent.CardRevealClicked ->
            updateReady(state) { content ->
                content.copy(
                    cards = content.cards.map { card ->
                        if (card.wordId == intent.wordId) card.copy(revealed = true) else card
                    },
                )
            } to null

        PracticeCardOnlyIntent.NextPageClicked ->
            updateReady(state) { content ->
                if (content.isLastPage()) {
                    content
                } else {
                    content.copy(pageIndex = content.pageIndex + 1)
                }
            } to null

        PracticeCardOnlyIntent.FinishClicked -> state to null

        PracticeCardOnlyIntent.ResultSaveSucceeded ->
            state to PracticeCardOnlyEffect.NavigateToResult

        PracticeCardOnlyIntent.BackClicked -> {
            val ready = state.status as? PracticeCardOnlyStatus.Ready
            val content = ready?.content
            if (content == null || content.pageIndex == 0) {
                state to PracticeCardOnlyEffect.NavigateBack
            } else {
                updateReady(state) {
                    it.copy(pageIndex = it.pageIndex - 1)
                } to null
            }
        }
    }

    private fun deckReady(deck: PracticeDeck): PracticeCardOnlyState {
        if (deck.challengeMode != PracticeChallengeMode.CardOnly || deck.prompts.isEmpty()) {
            return PracticeCardOnlyState(
                status = PracticeCardOnlyStatus.Error(
                    if (deck.prompts.isEmpty()) {
                        PracticeGameplayError.EmptyDeck
                    } else {
                        PracticeGameplayError.LoadFailed
                    },
                ),
            )
        }
        return PracticeCardOnlyState(
            status = PracticeCardOnlyStatus.Ready(
                content = PracticeCardOnlyReadyContent(
                    languageDirection = deck.languageDirection,
                    cards = deck.prompts.map { prompt ->
                        PracticeCardOnlyCard(
                            wordId = prompt.wordId,
                            promptText = prompt.promptText,
                            answerText = prompt.answerText,
                            categoryName = prompt.categoryName,
                        )
                    },
                ),
            ),
        )
    }

    private fun updateReady(
        state: PracticeCardOnlyState,
        transform: (PracticeCardOnlyReadyContent) -> PracticeCardOnlyReadyContent,
    ): PracticeCardOnlyState {
        val ready = state.status as? PracticeCardOnlyStatus.Ready ?: return state
        return state.copy(status = PracticeCardOnlyStatus.Ready(transform(ready.content)))
    }
}

internal fun PracticeCardOnlyReadyContent.pageCards(): List<PracticeCardOnlyCard> {
    val start = pageIndex * WordPracticeDimens.PRACTICE_CARD_ONLY_PAGE_SIZE
    return cards.drop(start).take(WordPracticeDimens.PRACTICE_CARD_ONLY_PAGE_SIZE)
}

internal fun PracticeCardOnlyReadyContent.isLastPage(): Boolean {
    val start = pageIndex * WordPracticeDimens.PRACTICE_CARD_ONLY_PAGE_SIZE
    return start + pageCards().size >= cards.size
}

internal fun PracticeCardOnlyReadyContent.progressCurrent(): Int =
    ((pageIndex + 1) * WordPracticeDimens.PRACTICE_CARD_ONLY_PAGE_SIZE).coerceAtMost(cards.size)
