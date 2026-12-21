package com.example.wordpracticeapp.data.mastery

import com.example.wordpracticeapp.domain.mastery.WordMasteryGrade
import com.example.wordpracticeapp.domain.mastery.WordMasteryRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.rpc
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

class SupabaseWordMasteryRepository(
    private val client: SupabaseClient,
) : WordMasteryRepository {
    override suspend fun applyGrades(grades: List<WordMasteryGrade>) {
        if (grades.isEmpty()) return
        client.postgrest.rpc(
            APPLY_MASTERY_GRADES_RPC,
            ApplyMasteryGradesRpcParams(
                grades = grades.map { grade ->
                    MasteryGradeDto(
                        wordId = grade.wordId,
                        correct = grade.correct,
                    )
                },
            ),
        )
    }

    private companion object {
        const val APPLY_MASTERY_GRADES_RPC = "apply_user_word_mastery_grades"
    }
}

@Serializable
private data class ApplyMasteryGradesRpcParams(
    @SerialName("p_grades") val grades: List<MasteryGradeDto>,
)

@Serializable
private data class MasteryGradeDto(
    @SerialName("word_id") val wordId: String,
    val correct: Boolean,
)
