package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarOutline
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.service.PronunciationPlayer
import com.example.data.localization.AppStrings
import com.example.data.model.NativeLanguage
import com.example.data.model.SavedPhrase
import com.example.ui.components.AudioPlayControls
import com.example.ui.theme.MasteryGold

@Composable
fun WordbookScreen(
    language: NativeLanguage,
    savedPhrases: List<SavedPhrase>,
    player: PronunciationPlayer,
    onUpdateMastery: (String, Int) -> Unit,
    onDeletePhrase: (String) -> Unit,
    onExploreLessons: () -> Unit
) {
    val strings = AppStrings.forLanguage(language)
    var searchQuery by remember { mutableStateOf("") }
    var flashcardMode by remember { mutableStateOf(false) }
    var cardIndex by remember { mutableIntStateOf(0) }
    var cardFlipped by remember { mutableStateOf(false) }

    val filtered by remember(savedPhrases, searchQuery) {
        derivedStateOf {
            val q = searchQuery.trim().lowercase()
            if (q.isEmpty()) savedPhrases
            else savedPhrases.filter {
                it.englishText.lowercase().contains(q) ||
                    it.nativeTranslation.lowercase().contains(q)
            }
        }
    }

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = strings.wordbookTitle,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${savedPhrases.size} synced phrases",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (savedPhrases.isNotEmpty()) {
                    FilledTonalButton(
                        onClick = {
                            flashcardMode = !flashcardMode
                            cardIndex = 0
                            cardFlipped = false
                        },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("wordbook_flashcard_toggle")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Style,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = if (flashcardMode) "List" else strings.studyCards)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (savedPhrases.isEmpty()) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(76.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.BookmarkBorder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(38.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = strings.wordbookEmptyTitle,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = strings.wordbookEmptyBody,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = onExploreLessons,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .height(50.dp)
                                .testTag("wordbook_explore_lessons")
                        ) {
                            Text(text = strings.allLessons)
                        }
                    }
                }
            } else if (flashcardMode) {
                val safeIndex = cardIndex.coerceIn(0, savedPhrases.lastIndex)
                val phrase = savedPhrases[safeIndex]

                Text(
                    text = "Card ${safeIndex + 1} of ${savedPhrases.size} • Tap card to flip",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(14.dp))

                Surface(
                    onClick = { cardFlipped = !cardFlipped },
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    shadowElevation = 3.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                        .testTag("wordbook_flashcard")
                ) {
                    AnimatedContent(
                        targetState = cardFlipped,
                        label = "flashcard_flip"
                    ) { flipped ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp)
                        ) {
                            Text(
                                text = if (flipped) {
                                    NativeLanguage.fromCode(phrase.nativeLanguage).nativeName.uppercase()
                                } else {
                                    "ENGLISH"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(
                                text = if (flipped) phrase.nativeTranslation else phrase.englishText,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            if (!flipped && phrase.phonetic.isNotBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "/${phrase.phonetic}/",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.height(18.dp))
                            AudioPlayControls(
                                textToSpeak = phrase.englishText,
                                utteranceKey = "fc_${phrase.phraseId}",
                                player = player,
                                listenLabel = strings.listenNormal,
                                slowLabel = strings.listenSlow
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = {
                            cardIndex = if (safeIndex > 0) safeIndex - 1 else savedPhrases.lastIndex
                            cardFlipped = false
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("flashcard_prev")
                    ) {
                        Text("Previous")
                    }
                    Button(
                        onClick = {
                            onUpdateMastery(phrase.phraseId, (phrase.masteryLevel.toInt() + 1).coerceAtMost(5))
                            cardIndex = (safeIndex + 1) % savedPhrases.size
                            cardFlipped = false
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("flashcard_next")
                    ) {
                        Text("Got it • Next")
                    }
                }
            } else {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text(strings.searchWordsHint) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "Search saved phrases"
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("wordbook_search_input")
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filtered, key = { it.phraseId }) { phrase ->
                        SavedPhraseCard(
                            phrase = phrase,
                            player = player,
                            listenLabel = strings.listenNormal,
                            slowLabel = strings.listenSlow,
                            onUpdateMastery = { level -> onUpdateMastery(phrase.phraseId, level) },
                            onDelete = { onDeletePhrase(phrase.phraseId) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SavedPhraseCard(
    phrase: SavedPhrase,
    player: PronunciationPlayer,
    listenLabel: String,
    slowLabel: String,
    onUpdateMastery: (Int) -> Unit,
    onDelete: () -> Unit
) {
    val mastery = phrase.masteryLevel.toInt().coerceIn(0, 5)
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("saved_phrase_${phrase.phraseId}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = phrase.englishText,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (phrase.phonetic.isNotBlank()) {
                        Text(
                            text = "/${phrase.phonetic}/",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("delete_phrase_${phrase.phraseId}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "Delete phrase",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = phrase.nativeTranslation,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))
            AudioPlayControls(
                textToSpeak = phrase.englishText,
                utteranceKey = "wb_${phrase.phraseId}",
                player = player,
                listenLabel = listenLabel,
                slowLabel = slowLabel
            )

            Spacer(modifier = Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Mastery:",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(6.dp))
                for (star in 1..5) {
                    IconButton(
                        onClick = { onUpdateMastery(star) },
                        modifier = Modifier.testTag("mastery_${phrase.phraseId}_$star")
                    ) {
                        Icon(
                            imageVector = if (star <= mastery) Icons.Rounded.Star else Icons.Rounded.StarOutline,
                            contentDescription = "Set mastery to $star",
                            tint = if (star <= mastery) MasteryGold else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
    }
}
