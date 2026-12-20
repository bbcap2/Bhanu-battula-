package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.service.PronunciationPlayer
import com.example.service.SpeechPracticeManager
import com.example.domain.StreakCalculator
import com.example.data.localization.AppStrings
import com.example.data.model.Lesson
import com.example.data.model.LessonPhrase
import com.example.data.model.NativeLanguage
import com.example.data.model.SavedPhrase
import com.example.ui.components.AudioPlayControls
import com.example.ui.components.SpeakPracticeCard
import com.example.ui.theme.BotanicalTeal
import com.example.ui.theme.MarigoldSaffron
import com.example.ui.theme.StreakFlameGold
import com.example.ui.viewmodel.LessonCompletionResult
import kotlinx.coroutines.delay

private enum class PlayerStage {
    PHRASES, QUIZ, SUMMARY
}

@Composable
fun LessonPlayerScreen(
    lesson: Lesson,
    language: NativeLanguage,
    savedPhrases: List<SavedPhrase>,
    player: PronunciationPlayer,
    speechManager: SpeechPracticeManager,
    completionResult: LessonCompletionResult?,
    onToggleSavePhrase: (String, LessonPhrase, Boolean) -> Unit,
    onCompleteLesson: (Lesson, Int, Int) -> Unit,
    onExit: () -> Unit
) {
    val strings = AppStrings.forLanguage(language)
    var stage by remember { mutableStateOf(PlayerStage.PHRASES) }
    var phraseIndex by remember { mutableIntStateOf(0) }
    var quizIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var correctAnswers by remember { mutableIntStateOf(0) }
    var secondsElapsed by remember { mutableIntStateOf(0) }

    LaunchedEffect(phraseIndex, stage) {
        speechManager.reset()
    }

    LaunchedEffect(stage) {
        if (stage != PlayerStage.SUMMARY) {
            while (true) {
                delay(1000L)
                secondsElapsed += 1
            }
        }
    }

    BackHandler(onBack = onExit)

    val totalSteps = lesson.phrases.size + lesson.quiz.size
    val currentStep = when (stage) {
        PlayerStage.PHRASES -> phraseIndex + 1
        PlayerStage.QUIZ -> lesson.phrases.size + quizIndex + 1
        PlayerStage.SUMMARY -> totalSteps
    }
    val progressFraction = if (totalSteps == 0) 1f else currentStep.toFloat() / totalSteps
    val timerText = StreakCalculator.formatCountdown(lesson.durationMinutes * 60, secondsElapsed)

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            // Top bar with Back, Progress Bar, and 5-minute countdown pill
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(
                    onClick = onExit,
                    modifier = Modifier.testTag("lesson_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier.size(24.dp)
                    )
                }
                LinearProgressIndicator(
                    progress = { progressFraction },
                    color = BotanicalTeal,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier
                        .weight(1f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(50))
                )
                Spacer(modifier = Modifier.width(10.dp))
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = "Session timer",
                            tint = MarigoldSaffron,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = timerText,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = lesson.titleFor(language),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(14.dp))

            AnimatedContent(
                targetState = stage,
                label = "lesson_stage_transition",
                modifier = Modifier.weight(1f)
            ) { activeStage ->
                when (activeStage) {
                    PlayerStage.PHRASES -> {
                        val phrase = lesson.phrases[phraseIndex]
                        val isSaved = savedPhrases.any { it.phraseId == phrase.phraseId }
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                        ) {
                            Text(
                                text = "Phrase ${phraseIndex + 1} of ${lesson.phrases.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            Surface(
                                shape = RoundedCornerShape(24.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                shadowElevation = 2.dp,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(22.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = MaterialTheme.colorScheme.primaryContainer
                                        ) {
                                            Text(
                                                text = "ENGLISH",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                            )
                                        }
                                        IconButton(
                                            onClick = {
                                                onToggleSavePhrase(lesson.lessonId, phrase, isSaved)
                                            },
                                            modifier = Modifier.testTag("lesson_save_phrase_button")
                                        ) {
                                            Icon(
                                                imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                                contentDescription = if (isSaved) strings.savedBadge else strings.savePhrase,
                                                tint = if (isSaved) MarigoldSaffron else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(24.dp)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = phrase.englishText,
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "/${phrase.phonetic}/",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Spacer(modifier = Modifier.height(16.dp))
                                    AudioPlayControls(
                                        textToSpeak = phrase.englishText,
                                        utteranceKey = phrase.phraseId,
                                        player = player,
                                        listenLabel = strings.listenNormal,
                                        slowLabel = strings.listenSlow
                                    )

                                    Spacer(modifier = Modifier.height(14.dp))
                                    SpeakPracticeCard(
                                        targetPhrase = phrase.englishText,
                                        speechManager = speechManager
                                    )

                                    Spacer(modifier = Modifier.height(18.dp))
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(14.dp)) {
                                            Text(
                                                text = language.nativeName.uppercase(),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = phrase.translationFor(language),
                                                style = MaterialTheme.typography.titleMedium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(14.dp))
                                    Text(
                                        text = "In conversation:",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = "\"${phrase.exampleSentence}\"",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    modifier = Modifier.padding(14.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Lightbulb,
                                        contentDescription = null,
                                        tint = BotanicalTeal,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = phrase.grammarTip,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(22.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (phraseIndex > 0) {
                                    OutlinedButton(
                                        onClick = { phraseIndex -= 1 },
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier
                                            .height(52.dp)
                                            .testTag("lesson_prev_phrase_button")
                                    ) {
                                        Text("Back")
                                    }
                                }
                                Button(
                                    onClick = {
                                        if (phraseIndex < lesson.phrases.lastIndex) {
                                            phraseIndex += 1
                                        } else {
                                            stage = PlayerStage.QUIZ
                                        }
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(52.dp)
                                        .testTag("lesson_next_button")
                                ) {
                                    Text(
                                        text = if (phraseIndex < lesson.phrases.lastIndex) {
                                            strings.nextPhrase
                                        } else {
                                            strings.startQuiz
                                        },
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }

                    PlayerStage.QUIZ -> {
                        val question = lesson.quiz[quizIndex]
                        val answered = selectedOption != null
                        val isCorrect = selectedOption == question.correctIndex

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                        ) {
                            Text(
                                text = "${strings.quizTitle} • ${quizIndex + 1} / ${lesson.quiz.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = question.promptFor(language),
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            if (language != NativeLanguage.EN && question.promptFor(language) != question.promptEnglish) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = question.promptEnglish,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Spacer(modifier = Modifier.height(18.dp))
                            question.options.forEachIndexed { idx, optionText ->
                                val isPicked = selectedOption == idx
                                val isRight = idx == question.correctIndex
                                val bgColor = when {
                                    !answered -> MaterialTheme.colorScheme.surface
                                    isRight -> MaterialTheme.colorScheme.tertiaryContainer
                                    isPicked -> MaterialTheme.colorScheme.errorContainer
                                    else -> MaterialTheme.colorScheme.surface
                                }
                                val borderColor = when {
                                    !answered -> MaterialTheme.colorScheme.outlineVariant
                                    isRight -> BotanicalTeal
                                    isPicked -> MaterialTheme.colorScheme.error
                                    else -> MaterialTheme.colorScheme.outlineVariant
                                }
                                Surface(
                                    onClick = {
                                        if (!answered) {
                                            selectedOption = idx
                                            if (idx == question.correctIndex) {
                                                correctAnswers += 1
                                            }
                                        }
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    color = bgColor,
                                    border = BorderStroke(if (isPicked || (answered && isRight)) 2.dp else 1.dp, borderColor),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 5.dp)
                                        .testTag("quiz_option_$idx")
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                                    ) {
                                        Text(
                                            text = optionText,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (answered && isRight) {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = "Correct",
                                                tint = BotanicalTeal,
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            if (answered) {
                                Spacer(modifier = Modifier.height(14.dp))
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = if (isCorrect) {
                                        MaterialTheme.colorScheme.tertiaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.secondaryContainer
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = if (isCorrect) strings.correctText else strings.tryAgainText,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = question.explanation,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(20.dp))
                                Button(
                                    onClick = {
                                        if (quizIndex < lesson.quiz.lastIndex) {
                                            quizIndex += 1
                                            selectedOption = null
                                        } else {
                                            val scorePercent = ((correctAnswers.toFloat() / lesson.quiz.size) * 100).toInt()
                                            val minutesSpent = ((secondsElapsed + 59) / 60).coerceAtLeast(lesson.durationMinutes)
                                            onCompleteLesson(lesson, scorePercent, minutesSpent)
                                            stage = PlayerStage.SUMMARY
                                        }
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                        .testTag("quiz_continue_button")
                                ) {
                                    Text(
                                        text = if (quizIndex < lesson.quiz.lastIndex) "Next Question" else strings.finishLesson,
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                            }
                        }
                    }

                    PlayerStage.SUMMARY -> {
                        val score = completionResult?.scorePercent
                            ?: ((correctAnswers.toFloat() / lesson.quiz.size.coerceAtLeast(1)) * 100).toInt()
                        val xpEarned = completionResult?.xpEarned ?: lesson.xpReward
                        val streak = completionResult?.newStreakDays ?: 1

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(96.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.secondaryContainer)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = null,
                                    tint = MarigoldSaffron,
                                    modifier = Modifier.size(52.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(18.dp))
                            Text(
                                text = strings.lessonCompleteTitle,
                                style = MaterialTheme.typography.displayMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = lesson.titleFor(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(22.dp))

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                SummaryBadge(
                                    label = "Quiz Score",
                                    value = "$score%",
                                    accent = BotanicalTeal,
                                    modifier = Modifier.weight(1f)
                                )
                                SummaryBadge(
                                    label = "XP Earned",
                                    value = "+$xpEarned",
                                    accent = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.weight(1f)
                                )
                                SummaryBadge(
                                    label = strings.streakLabel,
                                    value = "$streak d",
                                    accent = StreakFlameGold,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Spacer(modifier = Modifier.height(28.dp))
                            Button(
                                onClick = onExit,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .testTag("lesson_summary_done_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = MarigoldSaffron,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = "Back to Home", style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryBadge(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 8.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = accent,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
