package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class NativeLanguage(
    val code: String,
    val englishName: String,
    val nativeName: String,
    val shortBadge: String,
    val greeting: String
) {
    EN("EN", "English", "English", "EN", "Hello"),
    HI("HI", "Hindi", "हिन्दी", "हिं", "नमस्ते"),
    TE("TE", "Telugu", "తెలుగు", "తె", "నమస్కారం"),
    TA("TA", "Tamil", "தமிழ்", "த", "வணக்கம்"),
    KN("KN", "Kannada", "ಕನ್ನಡ", "ಕ", "ನಮಸ್ಕಾರ"),
    ML("ML", "Malayalam", "മലയാളം", "മ", "നമസ്കാരം"),
    BN("BN", "Bengali", "বাংলা", "বা", "নমস্কার"),
    MR("MR", "Marathi", "मराठी", "म", "नमस्कार"),
    GU("GU", "Gujarati", "ગુજરાતી", "ગુ", "નમસ્તે"),
    PA("PA", "Punjabi", "ਪੰਜਾਬੀ", "ਪੰ", "ਸਤ ਸ੍ਰੀ ਅਕਾਲ");

    companion object {
        fun fromCode(code: String?): NativeLanguage =
            entries.firstOrNull { it.code == code } ?: EN
    }
}

enum class ProficiencyLevel(val code: String) {
    BEGINNER("BEGINNER"),
    ELEMENTARY("ELEMENTARY"),
    INTERMEDIATE("INTERMEDIATE");

    companion object {
        fun fromCode(code: String?): ProficiencyLevel =
            entries.firstOrNull { it.code == code } ?: BEGINNER
    }
}

enum class PlanTier(val code: String) {
    FREE("FREE"),
    PREMIUM("PREMIUM");

    companion object {
        fun fromCode(code: String?): PlanTier =
            entries.firstOrNull { it.code == code } ?: FREE
    }
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Learner",
    val nativeLanguage: String = NativeLanguage.HI.code,
    val proficiencyLevel: String = ProficiencyLevel.BEGINNER.code,
    val dailyGoalMinutes: Long = 5L,
    val streakDays: Long = 0L,
    val longestStreak: Long = 0L,
    val totalXp: Long = 0L,
    val totalMinutesLearned: Long = 0L,
    val lastPracticeDate: String? = null,
    val planTier: String = PlanTier.FREE.code,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    val languageEnum: NativeLanguage get() = NativeLanguage.fromCode(nativeLanguage)
    val levelEnum: ProficiencyLevel get() = ProficiencyLevel.fromCode(proficiencyLevel)
    val tierEnum: PlanTier get() = PlanTier.fromCode(planTier)
    val hasPremiumAccess: Boolean get() = tierEnum == PlanTier.PREMIUM
}

@Keep
@IgnoreExtraProperties
data class LessonProgress(
    @DocumentId val id: String = "",
    val userId: String = "",
    val lessonId: String = "",
    val completed: Boolean = false,
    val bestScore: Long = 0L,
    val attempts: Long = 0L,
    val minutesSpent: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SavedPhrase(
    @DocumentId val id: String = "",
    val userId: String = "",
    val phraseId: String = "",
    val lessonId: String = "",
    val englishText: String = "",
    val phonetic: String = "",
    val nativeLanguage: String = NativeLanguage.HI.code,
    val nativeTranslation: String = "",
    val masteryLevel: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class LessonPhrase(
    val phraseId: String,
    val englishText: String,
    val phonetic: String,
    val exampleSentence: String,
    val grammarTip: String,
    val translations: Map<NativeLanguage, String>
) {
    fun translationFor(language: NativeLanguage): String =
        translations[language] ?: translations[NativeLanguage.EN] ?: englishText
}

data class QuizQuestion(
    val questionId: String,
    val promptEnglish: String,
    val promptNative: Map<NativeLanguage, String>,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
) {
    fun promptFor(language: NativeLanguage): String =
        promptNative[language] ?: promptEnglish
}

enum class LessonUnit(val order: Int) {
    FOUNDATIONS(1),
    WORK_AND_TRAVEL(2),
    SOCIAL_FLUENCY(3)
}

data class Lesson(
    val lessonId: String,
    val unit: LessonUnit,
    val level: ProficiencyLevel,
    val durationMinutes: Int,
    val xpReward: Int,
    val premiumOnly: Boolean,
    val title: Map<NativeLanguage, String>,
    val subtitle: Map<NativeLanguage, String>,
    val phrases: List<LessonPhrase>,
    val quiz: List<QuizQuestion>
) {
    fun titleFor(language: NativeLanguage): String =
        title[language] ?: title[NativeLanguage.EN] ?: lessonId

    fun subtitleFor(language: NativeLanguage): String =
        subtitle[language] ?: subtitle[NativeLanguage.EN] ?: ""
}

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
