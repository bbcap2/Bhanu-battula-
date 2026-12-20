package com.example.ui.navigation

object E5mRoutes {
    const val ROUTE_HOME = "home"
    const val ROUTE_LESSONS = "lessons"
    const val ROUTE_WORDBOOK = "wordbook"
    const val ROUTE_PROFILE = "profile"
    const val ARG_LESSON_ID = "lessonId"
    const val ROUTE_LESSON_PLAYER = "lesson/{$ARG_LESSON_ID}"

    fun lessonPlayer(lessonId: String): String = "lesson/$lessonId"
}
