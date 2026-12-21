package com.example.wordpracticeapp.domain.setnote

interface SetNoteRepository {
    suspend fun updateWordNote(wordId: String, note: String?)
}
