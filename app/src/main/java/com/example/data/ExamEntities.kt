package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exam_papers")
data class ExamPaperEntity(
    @PrimaryKey val paperId: String,
    val board: String, // "OPSC", "OSSC", "OSSSC", "CA", "SHOP"
    val categoryId: String, // e.g. "OPSC_ASO", "OSSC_CGLRE", "OSSC_CHSL", "OSSC_CTSRE", "OSSC_JE", "OSSSC_CRE", "OSSSC_NURSING", "OSSSC_FOREST"
    val sectionType: String, // "MOCK", "PYQ", "CURRENT_AFFAIRS", "NOTIFICATION", "SHOP"
    val filterTag: String, // e.g. "CGLRE", "Daily", "ODIA", "OPSC"
    val title: String, // e.g. "CGLRE – 2023 (Prelims)"
    val subtitle: String, // e.g. "100 Questions • 120 Minutes"
    val headlineMeta: String, // e.g. date or subject description for Current Affairs / Notification / Shop
    val totalQuestionsLabel: Int, // 100 shown in instructions header like screenshot
    val actualMcqCount: Int, // number of interactive MCQs stored locally in pack
    val totalMarks: Int,
    val durationMinutes: Int,
    val sizeKb: Int,
    val isDownloaded: Boolean = false,
    val downloadedAt: Long? = null,
    val lastScore: Int? = null,
    val lastAccuracy: Int? = null,
    val attemptCount: Int = 0
)

@Entity(tableName = "mcq_questions", primaryKeys = ["paperId", "questionNumber"])
data class McqQuestionEntity(
    val paperId: String,
    val questionNumber: Int,
    val subject: String,
    val questionText: String,
    val questionTextOdia: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctOptionIndex: Int, // 0 = A, 1 = B, 2 = C, 3 = D
    val explanation: String,
    val isBookmarked: Boolean = false
)

@Entity(tableName = "exam_attempts")
data class ExamAttemptEntity(
    @PrimaryKey(autoGenerate = true) val attemptId: Long = 0,
    val paperId: String,
    val paperTitle: String,
    val board: String,
    val categoryId: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val wrongCount: Int,
    val unattemptedCount: Int,
    val scaledScoreOutOf100: Int,
    val accuracyPercent: Int,
    val timeTakenSeconds: Int,
    val timestamp: Long,
    val answersEncoded: String // format: "1:1;2:0;3:-1..."
)

@Entity(tableName = "app_preferences")
data class AppPreferenceEntity(
    @PrimaryKey val id: Int = 1,
    val themeModeName: String = "PAPER_MODE",
    val notificationsEnabled: Boolean = true,
    val showOdiaTranslation: Boolean = false,
    val questionFontScale: Float = 1.0f
)
