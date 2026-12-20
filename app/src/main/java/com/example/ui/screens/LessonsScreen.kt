package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.localization.AppStrings
import com.example.data.model.Lesson
import com.example.data.model.LessonProgress
import com.example.data.model.LessonUnit
import com.example.data.model.NativeLanguage
import com.example.ui.components.LanguageSelectorPill
import com.example.ui.theme.BotanicalTeal
import com.example.ui.theme.MarigoldSaffron

@Composable
fun LessonsScreen(
    language: NativeLanguage,
    lessons: List<Lesson>,
    progressMap: Map<String, LessonProgress>,
    hasPremium: Boolean,
    onOpenLanguagePicker: () -> Unit,
    onOpenLesson: (Lesson) -> Unit
) {
    val strings = AppStrings.forLanguage(language)
    var searchQuery by remember { mutableStateOf("") }
    var selectedUnit by remember { mutableStateOf<LessonUnit?>(null) }

    val filteredLessons by remember(lessons, searchQuery, selectedUnit, language) {
        derivedStateOf {
            lessons.filter { lesson ->
                val matchesUnit = selectedUnit == null || lesson.unit == selectedUnit
                val q = searchQuery.trim().lowercase()
                val matchesQuery = q.isEmpty() ||
                    lesson.titleFor(language).lowercase().contains(q) ||
                    lesson.titleFor(NativeLanguage.EN).lowercase().contains(q) ||
                    lesson.subtitleFor(language).lowercase().contains(q)
                matchesUnit && matchesQuery
            }
        }
    }

    val groupedLessons by remember(filteredLessons) {
        derivedStateOf {
            filteredLessons.groupBy { it.unit }.toSortedMap(compareBy { it.order })
        }
    }

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
        ) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = strings.allLessons,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    LanguageSelectorPill(
                        language = language,
                        onClick = onOpenLanguagePicker
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text(strings.searchLessonsHint) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "Search lessons"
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
                        .testTag("lessons_search_input")
                )
            }

            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                ) {
                    FilterChip(
                        selected = selectedUnit == null,
                        onClick = { selectedUnit = null },
                        label = { Text("All (${lessons.size})") },
                        modifier = Modifier.testTag("unit_filter_all")
                    )
                    LessonUnit.entries.forEach { unit ->
                        FilterChip(
                            selected = selectedUnit == unit,
                            onClick = { selectedUnit = unit },
                            label = {
                                Text(
                                    text = AppStrings.unitTitle(unit, language).substringAfter("• ").trim(),
                                    maxLines = 1
                                )
                            },
                            modifier = Modifier.testTag("unit_filter_${unit.name}")
                        )
                    }
                }
            }

            groupedLessons.forEach { (unit, unitLessons) ->
                item(key = "header_${unit.name}") {
                    Text(
                        text = AppStrings.unitTitle(unit, language),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }
                items(unitLessons, key = { it.lessonId }) { lesson ->
                    val progress = progressMap[lesson.lessonId]
                    val isLocked = lesson.premiumOnly && !hasPremium
                    LessonCatalogCard(
                        lesson = lesson,
                        language = language,
                        progress = progress,
                        isLocked = isLocked,
                        onClick = { onOpenLesson(lesson) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}

@Composable
private fun LessonCatalogCard(
    lesson: Lesson,
    language: NativeLanguage,
    progress: LessonProgress?,
    isLocked: Boolean,
    onClick: () -> Unit
) {
    val strings = AppStrings.forLanguage(language)
    val completed = progress?.completed == true

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = 1.dp,
            color = if (completed) BotanicalTeal.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("lesson_card_${lesson.lessonId}")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        when {
                            completed -> MaterialTheme.colorScheme.tertiaryContainer
                            isLocked -> MaterialTheme.colorScheme.secondaryContainer
                            else -> MaterialTheme.colorScheme.primaryContainer
                        }
                    )
            ) {
                Icon(
                    imageVector = when {
                        completed -> Icons.Rounded.CheckCircle
                        isLocked -> Icons.Rounded.Lock
                        else -> Icons.Rounded.PlayArrow
                    },
                    contentDescription = null,
                    tint = when {
                        completed -> BotanicalTeal
                        isLocked -> MarigoldSaffron
                        else -> MaterialTheme.colorScheme.primary
                    },
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (lesson.premiumOnly) MarigoldSaffron else BotanicalTeal.copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = if (lesson.premiumOnly) strings.plusLabel else strings.freeLabel,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (lesson.premiumOnly) Color.White else BotanicalTeal,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = AppStrings.levelLabel(lesson.level, language),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = lesson.titleFor(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = lesson.subtitleFor(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (completed) {
                        "${lesson.durationMinutes} min • ${strings.completedLabel} (${progress?.bestScore}%)"
                    } else {
                        "${lesson.durationMinutes} min • ${lesson.phrases.size} phrases • +${lesson.xpReward} XP"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = if (completed) BotanicalTeal else MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
