package com.example.domain

import com.example.data.model.Lesson
import com.example.data.model.LessonProgress

data class CurriculumSummary(
    val nextLesson: Lesson,
    val completedCount: Int,
    val totalCount: Int,
    val completionFraction: Float
)

object GetRecommendedLessonUseCase {
    operator fun invoke(
        lessons: List<Lesson>,
        progressMap: Map<String, LessonProgress>,
        hasPremium: Boolean
    ): CurriculumSummary {
        val completedCount = progressMap.values.count { it.completed }
        val nextLesson = lessons.firstOrNull { lesson ->
            (!lesson.premiumOnly || hasPremium) && progressMap[lesson.lessonId]?.completed != true
        } ?: lessons.first()
        val fraction = if (lessons.isEmpty()) 0f else completedCount.toFloat() / lessons.size
        return CurriculumSummary(
            nextLesson = nextLesson,
            completedCount = completedCount,
            totalCount = lessons.size,
            completionFraction = fraction
        )
    }
}
