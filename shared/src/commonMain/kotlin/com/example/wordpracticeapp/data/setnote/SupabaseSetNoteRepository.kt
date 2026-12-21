package com.example.wordpracticeapp.data.setnote

import com.example.wordpracticeapp.data.words.UserWordIdRow
import com.example.wordpracticeapp.domain.setnote.SetNoteRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

class SupabaseSetNoteRepository(
    private val client: SupabaseClient,
) : SetNoteRepository {
    override suspend fun updateWordNote(wordId: String, note: String?) {
        val updated =
            client.postgrest.from(USER_WORDS_TABLE).update(
                update = {
                    if (note == null) {
                        setToNull("note")
                    } else {
                        set("note", note)
                    }
                },
                request = {
                    filter {
                        eq("id", wordId)
                    }
                    select(Columns.list("id"))
                },
            ).decodeList<UserWordIdRow>()
        if (updated.isEmpty()) {
            error("user_words note update matched 0 rows for id=$wordId")
        }
    }

    companion object {
        private const val USER_WORDS_TABLE = "user_words"
    }
}
