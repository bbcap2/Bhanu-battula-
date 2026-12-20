package com.example.domain

data class WordMatch(
    val word: String,
    val matched: Boolean
)

data class PronunciationResult(
    val spokenTranscript: String,
    val matchPercent: Int,
    val wordMatches: List<WordMatch>,
    val feedback: String
)

object PronunciationScorer {
    fun evaluate(targetPhrase: String, spokenTranscript: String): PronunciationResult {
        val targetTokens = tokenize(targetPhrase)
        val spokenTokens = tokenize(spokenTranscript)

        if (targetTokens.isEmpty()) {
            return PronunciationResult(spokenTranscript, 100, emptyList(), "Great speaking!")
        }

        val spokenSet = spokenTokens.toMutableList()
        val matches = targetTokens.map { word ->
            val exactIndex = spokenSet.indexOfFirst { it == word }
            val fuzzyIndex = if (exactIndex >= 0) exactIndex else spokenSet.indexOfFirst {
                isSimilar(it, word)
            }
            if (fuzzyIndex >= 0) {
                spokenSet.removeAt(fuzzyIndex)
                WordMatch(word = word, matched = true)
            } else {
                WordMatch(word = word, matched = false)
            }
        }

        val matchedCount = matches.count { it.matched }
        val percent = ((matchedCount.toFloat() / targetTokens.size) * 100).toInt().coerceIn(0, 100)
        val feedback = when {
            percent >= 90 -> "Excellent clarity! Sounded very natural."
            percent >= 65 -> "Good job! Try speaking the highlighted words slowly."
            else -> "Nice attempt — listen to the slow audio and try once more."
        }
        return PronunciationResult(
            spokenTranscript = spokenTranscript.trim(),
            matchPercent = percent,
            wordMatches = matches,
            feedback = feedback
        )
    }

    private fun tokenize(text: String): List<String> = text
        .lowercase()
        .replace(Regex("[^a-z0-9'\\s]"), " ")
        .split(Regex("\\s+"))
        .filter { it.isNotBlank() }

    private fun isSimilar(a: String, b: String): Boolean {
        if (a == b) return true
        if (a.length <= 2 || b.length <= 2) return false
        return levenshteinDistance(a, b) <= 1
    }

    private fun levenshteinDistance(a: String, b: String): Int {
        val dp = IntArray(b.length + 1) { it }
        for (i in 1..a.length) {
            var prev = dp[0]
            dp[0] = i
            for (j in 1..b.length) {
                val temp = dp[j]
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                dp[j] = minOf(dp[j] + 1, dp[j - 1] + 1, prev + cost)
                prev = temp
            }
        }
        return dp[b.length]
    }
}
