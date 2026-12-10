package com.example.wordpracticeapp.domain.words

interface WordsRepository {
    suspend fun getWordsLibrary(): WordsLibrary
}