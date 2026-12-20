package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.curriculum.LessonCatalog
import com.example.data.firebase.E5mRepository
import com.example.data.model.Lesson
import com.example.data.model.LessonPhrase
import com.example.data.model.LessonProgress
import com.example.data.model.NativeLanguage
import com.example.data.model.ProficiencyLevel
import com.example.data.model.SavedPhrase
import com.example.data.model.UiState
import com.example.data.model.UserProfile
import com.example.domain.StreakCalculator
import com.example.service.CrashReporter
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class LessonCompletionResult(
    val lessonId: String,
    val scorePercent: Int,
    val xpEarned: Int,
    val newStreakDays: Int
)

class E5mViewModel(
    private val repository: E5mRepository,
    val currentUserId: String,
    initialDisplayName: String,
    initialLanguage: NativeLanguage
) : ViewModel() {

    private val _selectedLanguageOverride = MutableStateFlow(initialLanguage)
    val activeLanguage: StateFlow<NativeLanguage> = _selectedLanguageOverride.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val _lastCompletion = MutableStateFlow<LessonCompletionResult?>(null)
    val lastCompletion: StateFlow<LessonCompletionResult?> = _lastCompletion.asStateFlow()

    val lessons: List<Lesson> = LessonCatalog.allLessons

    val profileState: StateFlow<UiState<UserProfile?>> = repository.observeProfile(currentUserId)
        .map<UserProfile?, UiState<UserProfile?>> { profile ->
            if (profile != null) {
                _selectedLanguageOverride.value = profile.languageEnum
            }
            UiState.Success(profile)
        }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing profile", rootError)
            emit(UiState.Error(rootError.message ?: "Unable to sync your profile."))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = UiState.Loading
        )

    val progressState: StateFlow<UiState<Map<String, LessonProgress>>> =
        repository.observeLessonProgress(currentUserId)
            .map<List<LessonProgress>, UiState<Map<String, LessonProgress>>> { list ->
                UiState.Success(list.associateBy { it.lessonId })
            }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing lesson progress", rootError)
                emit(UiState.Error(rootError.message ?: "Unable to sync lesson progress."))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    val savedPhrasesState: StateFlow<UiState<List<SavedPhrase>>> =
        repository.observeSavedPhrases(currentUserId)
            .map<List<SavedPhrase>, UiState<List<SavedPhrase>>> { list ->
                UiState.Success(
                    list.sortedByDescending { it.updatedAt?.seconds ?: 0L }
                )
            }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing saved phrases", rootError)
                emit(UiState.Error(rootError.message ?: "Unable to sync your wordbook."))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    init {
        CrashReporter.setUserIdentifier(currentUserId)
        CrashReporter.setCustomContext("native_language", initialLanguage.code)
        viewModelScope.launch {
            repository.ensureProfileExists(
                userId = currentUserId,
                displayName = initialDisplayName,
                preferredLanguage = initialLanguage
            ).onFailure {
                _snackbarMessage.value = "Could not initialize cloud profile. Check your connection."
            }
        }
    }

    fun selectLanguage(language: NativeLanguage) {
        _selectedLanguageOverride.value = language
        CrashReporter.setCustomContext("native_language", language.code)
        viewModelScope.launch {
            repository.updatePreferences(
                userId = currentUserId,
                nativeLanguage = language
            ).onFailure {
                _snackbarMessage.value = "Language changed locally; sync will retry."
            }
        }
    }

    fun selectProficiency(level: ProficiencyLevel) {
        viewModelScope.launch {
            repository.updatePreferences(
                userId = currentUserId,
                proficiencyLevel = level
            ).onFailure {
                _snackbarMessage.value = "Could not update English level."
            }
        }
    }

    fun selectDailyGoal(minutes: Int) {
        viewModelScope.launch {
            repository.updatePreferences(
                userId = currentUserId,
                dailyGoalMinutes = minutes
            ).onFailure {
                _snackbarMessage.value = "Could not update daily goal."
            }
        }
    }

    fun updateDisplayName(name: String) {
        if (name.isBlank()) return
        viewModelScope.launch {
            repository.updatePreferences(
                userId = currentUserId,
                displayName = name
            ).onSuccess {
                _snackbarMessage.value = "Display name updated."
            }.onFailure {
                _snackbarMessage.value = "Could not update display name."
            }
        }
    }

    fun toggleSavePhrase(lessonId: String, phrase: LessonPhrase, currentlySaved: Boolean) {
        viewModelScope.launch {
            if (currentlySaved) {
                repository.deleteSavedPhrase(currentUserId, phrase.phraseId)
                    .onSuccess { _snackbarMessage.value = "Removed from Wordbook" }
                    .onFailure { _snackbarMessage.value = "Could not remove phrase." }
            } else {
                repository.savePhrase(
                    userId = currentUserId,
                    lessonId = lessonId,
                    phrase = phrase,
                    language = _selectedLanguageOverride.value
                )
                    .onSuccess { _snackbarMessage.value = "Saved to Wordbook" }
                    .onFailure { _snackbarMessage.value = "Could not save phrase." }
            }
        }
    }

    fun updatePhraseMastery(phraseId: String, newLevel: Int) {
        viewModelScope.launch {
            repository.updatePhraseMastery(currentUserId, phraseId, newLevel)
                .onFailure { _snackbarMessage.value = "Could not update mastery level." }
        }
    }

    fun deleteSavedPhrase(phraseId: String) {
        viewModelScope.launch {
            repository.deleteSavedPhrase(currentUserId, phraseId)
                .onSuccess { _snackbarMessage.value = "Phrase removed" }
                .onFailure { _snackbarMessage.value = "Could not delete phrase." }
        }
    }

    fun completeLesson(
        lesson: Lesson,
        scorePercent: Int,
        minutesSpent: Int
    ) {
        val currentProfile = (profileState.value as? UiState.Success)?.data ?: UserProfile(
            userId = currentUserId,
            nativeLanguage = _selectedLanguageOverride.value.code
        )
        val existingProgress = (progressState.value as? UiState.Success)?.data?.get(lesson.lessonId)
        val xpEarned = StreakCalculator.calculateLessonXp(lesson.xpReward, scorePercent)

        viewModelScope.launch {
            repository.recordLessonCompletion(
                userId = currentUserId,
                lessonId = lesson.lessonId,
                scorePercent = scorePercent,
                minutesSpent = minutesSpent.coerceAtLeast(1),
                xpEarned = xpEarned,
                currentProfile = currentProfile,
                existingProgress = existingProgress
            ).onSuccess { newStreak ->
                _lastCompletion.value = LessonCompletionResult(
                    lessonId = lesson.lessonId,
                    scorePercent = scorePercent,
                    xpEarned = xpEarned,
                    newStreakDays = newStreak
                )
            }.onFailure {
                _snackbarMessage.value = "Could not save progress right now."
            }
        }
    }

    fun clearLastCompletion() {
        _lastCompletion.value = null
    }

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    private companion object {
        const val TAG = "E5mViewModel"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
