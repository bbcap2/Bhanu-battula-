package com.example.service

import android.util.Log
import com.google.firebase.crashlytics.FirebaseCrashlytics

object CrashReporter {
    private const val TAG = "CrashReporter"

    fun setUserIdentifier(userId: String) {
        runCatching {
            FirebaseCrashlytics.getInstance().setUserId(userId)
        }.onFailure {
            Log.d(TAG, "Crashlytics unavailable for setUserId: ${it.message}")
        }
    }

    fun setCustomContext(key: String, value: String) {
        runCatching {
            FirebaseCrashlytics.getInstance().setCustomKey(key, value)
        }.onFailure {
            Log.d(TAG, "Crashlytics unavailable for custom key: ${it.message}")
        }
    }

    fun logBreadcrumb(message: String) {
        runCatching {
            FirebaseCrashlytics.getInstance().log(message)
        }.onFailure {
            Log.d(TAG, "Crashlytics breadcrumb skipped: $message")
        }
    }

    fun recordNonFatal(throwable: Throwable, contextMessage: String) {
        runCatching {
            val crashlytics = FirebaseCrashlytics.getInstance()
            crashlytics.log(contextMessage)
            crashlytics.recordException(throwable)
        }.onFailure {
            Log.w(TAG, "Crashlytics recordNonFatal skipped ($contextMessage): ${throwable.message}")
        }
    }
}
