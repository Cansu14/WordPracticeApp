package com.example.wordpracticeapp.domain.setnote

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class UpdateWordNoteParams(
    val wordId: String,
    val note: String?,
)

class UpdateWordNoteUseCaseImpl(
    private val repository: SetNoteRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<UpdateWordNoteParams, Unit>(coroutineContext) {
    override fun execute(params: UpdateWordNoteParams): Flow<Unit> = flow {
        val normalized = params.note?.normalizedWordNoteOrNull()
        if (normalized != null && normalized.length > WordNoteLimits.MAX_LENGTH) {
            throw SetNoteTooLongException()
        }
        repository.updateWordNote(
            wordId = params.wordId,
            note = normalized,
        )
        emit(Unit)
    }
}

class SetNoteTooLongException : IllegalArgumentException("Word note exceeds max length")
