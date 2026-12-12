package com.example.wordpracticeapp.domain.addword

data class ResolveWordTranslationParams(
    val term: String,
    /** When false, translate/lookup only — do not insert into `pool_words`. */
    val persist: Boolean,
)
