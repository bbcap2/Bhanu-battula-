package com.example.data.firebase

import android.content.Context
import com.example.R
import com.example.data.model.LessonPhrase
import com.example.data.model.LessonProgress
import com.example.data.model.NativeLanguage
import com.example.data.model.PlanTier
import com.example.data.model.ProficiencyLevel
import com.example.data.model.SavedPhrase
import com.example.data.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import com.example.domain.StreakCalculator

class E5mRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    private fun checkUserMatches(expectedUserId: String) {
        val activeUid = requireUserId()
        check(activeUid == expectedUserId) { "Signed-in user changed; refusing cross-user operation." }
    }

    fun observeProfile(userId: String): Flow<UserProfile?> = flow {
        if (userId.isBlank()) return@flow
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    if (!snapshot.exists()) {
                        null
                    } else {
                        snapshot.toObject(
                            UserProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeLessonProgress(userId: String): Flow<List<LessonProgress>> = flow {
        if (userId.isBlank()) return@flow
        val path = "users/$userId/lesson_progress"
        emitAll(
            db.collection("users").document(userId)
                .collection("lesson_progress")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        LessonProgress::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeSavedPhrases(userId: String): Flow<List<SavedPhrase>> = flow {
        if (userId.isBlank()) return@flow
        val path = "users/$userId/saved_phrases"
        emitAll(
            db.collection("users").document(userId)
                .collection("saved_phrases")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        SavedPhrase::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureProfileExists(
        userId: String,
        displayName: String,
        preferredLanguage: NativeLanguage
    ): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            checkUserMatches(userId)
            val docRef = db.collection("users").document(userId)
            val existingSnap = docRef.get().await()
            if (!existingSnap.exists()) {
                val safeName = displayName.trim().ifBlank { "Learner" }.take(80)
                val payload = mapOf(
                    "userId" to userId,
                    "displayName" to safeName,
                    "nativeLanguage" to preferredLanguage.code,
                    "proficiencyLevel" to ProficiencyLevel.BEGINNER.code,
                    "dailyGoalMinutes" to 5L,
                    "streakDays" to 0L,
                    "longestStreak" to 0L,
                    "totalXp" to 0L,
                    "totalMinutesLearned" to 0L,
                    "planTier" to PlanTier.FREE.code,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updatePreferences(
        userId: String,
        displayName: String? = null,
        nativeLanguage: NativeLanguage? = null,
        proficiencyLevel: ProficiencyLevel? = null,
        dailyGoalMinutes: Int? = null
    ): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            checkUserMatches(userId)
            val updates = mutableMapOf<String, Any>(
                "updatedAt" to FieldValue.serverTimestamp()
            )
            displayName?.let {
                val trimmed = it.trim().take(80)
                require(trimmed.isNotEmpty()) { "Display name cannot be blank" }
                updates["displayName"] = trimmed
            }
            nativeLanguage?.let { updates["nativeLanguage"] = it.code }
            proficiencyLevel?.let { updates["proficiencyLevel"] = it.code }
            dailyGoalMinutes?.let {
                require(it in listOf(5, 10, 15, 20)) { "Daily goal must be 5, 10, 15, or 20 minutes" }
                updates["dailyGoalMinutes"] = it.toLong()
            }
            db.collection("users").document(userId).update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun recordLessonCompletion(
        userId: String,
        lessonId: String,
        scorePercent: Int,
        minutesSpent: Int,
        xpEarned: Int,
        currentProfile: UserProfile,
        existingProgress: LessonProgress?
    ): Result<Int> {
        val safeLessonId = lessonId.trim()
        val progressPath = "users/$userId/lesson_progress/$safeLessonId"
        return try {
            checkUserMatches(userId)
            require(safeLessonId.matches(Regex("^[a-zA-Z0-9_\\-]+$"))) { "Invalid lesson ID" }
            val clampedScore = scorePercent.coerceIn(0, 100).toLong()
            val clampedMinutes = minutesSpent.coerceIn(1, 120).toLong()
            val clampedXp = xpEarned.coerceIn(0, 5000).toLong()

            val progressRef = db.collection("users").document(userId)
                .collection("lesson_progress").document(safeLessonId)
            val profileRef = db.collection("users").document(userId)

            val streakUpdate = StreakCalculator.calculateNextStreak(
                currentStreak = currentProfile.streakDays,
                longestStreak = currentProfile.longestStreak,
                lastPracticeDate = currentProfile.lastPracticeDate
            )
            val newStreak = streakUpdate.streakDays
            val newLongestStreak = streakUpdate.longestStreak
            val todayIso = streakUpdate.todayIsoDate
            val newTotalXp = (currentProfile.totalXp + clampedXp).coerceAtMost(10_000_000L)
            val newTotalMinutes = (currentProfile.totalMinutesLearned + clampedMinutes).coerceAtMost(1_000_000L)

            val batch = db.batch()
            if (existingProgress == null) {
                batch.set(
                    progressRef,
                    mapOf(
                        "userId" to userId,
                        "lessonId" to safeLessonId,
                        "completed" to true,
                        "bestScore" to clampedScore,
                        "attempts" to 1L,
                        "minutesSpent" to clampedMinutes,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            } else {
                batch.update(
                    progressRef,
                    mapOf(
                        "completed" to true,
                        "bestScore" to maxOf(existingProgress.bestScore, clampedScore),
                        "attempts" to (existingProgress.attempts + 1L).coerceAtMost(10_000L),
                        "minutesSpent" to (existingProgress.minutesSpent + clampedMinutes).coerceAtMost(1000L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }

            batch.update(
                profileRef,
                mapOf(
                    "streakDays" to newStreak,
                    "longestStreak" to newLongestStreak,
                    "totalXp" to newTotalXp,
                    "totalMinutesLearned" to newTotalMinutes,
                    "lastPracticeDate" to todayIso,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
            batch.commit().await()
            Result.success(newStreak.toInt())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, progressPath)
            Result.failure(e)
        }
    }

    suspend fun savePhrase(
        userId: String,
        lessonId: String,
        phrase: LessonPhrase,
        language: NativeLanguage
    ): Result<Unit> {
        val docPath = "users/$userId/saved_phrases/${phrase.phraseId}"
        return try {
            checkUserMatches(userId)
            val docRef = db.collection("users").document(userId)
                .collection("saved_phrases").document(phrase.phraseId)
            val payload = mapOf(
                "userId" to userId,
                "phraseId" to phrase.phraseId,
                "lessonId" to lessonId,
                "englishText" to phrase.englishText.take(240),
                "phonetic" to phrase.phonetic.take(240),
                "nativeLanguage" to language.code,
                "nativeTranslation" to phrase.translationFor(language).take(300),
                "masteryLevel" to 1L,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updatePhraseMastery(
        userId: String,
        phraseId: String,
        masteryLevel: Int
    ): Result<Unit> {
        val docPath = "users/$userId/saved_phrases/$phraseId"
        return try {
            checkUserMatches(userId)
            val clamped = masteryLevel.coerceIn(0, 5).toLong()
            db.collection("users").document(userId)
                .collection("saved_phrases").document(phraseId)
                .update(
                    mapOf(
                        "masteryLevel" to clamped,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteSavedPhrase(userId: String, phraseId: String): Result<Unit> {
        val docPath = "users/$userId/saved_phrases/$phraseId"
        return try {
            checkUserMatches(userId)
            db.collection("users").document(userId)
                .collection("saved_phrases").document(phraseId)
                .delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
