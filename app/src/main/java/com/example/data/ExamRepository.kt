package com.example.data

import com.example.ui.theme.AppThemeMode
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow

class ExamRepository(private val dao: ExamDao) {

    val allPapers: Flow<List<ExamPaperEntity>> = dao.observeAllPapers()
    val allAttempts: Flow<List<ExamAttemptEntity>> = dao.observeAllAttempts()
    val bookmarkedQuestions: Flow<List<McqQuestionEntity>> = dao.observeBookmarkedQuestions()
    val preferences: Flow<AppPreferenceEntity?> = dao.observePreferences()

    suspend fun ensureSeeded() {
        if (dao.getPreferences() == null) {
            dao.savePreferences(AppPreferenceEntity())
        }
        if (dao.getPaperCount() == 0) {
            dao.insertPapers(DemoExamCatalog.initialDemoPapers())
        }
    }

    suspend fun downloadMcqPackOffline(
        paperId: String,
        onProgress: (Int) -> Unit
    ) {
        val paper = dao.getPaperById(paperId) ?: return
        onProgress(18)
        delay(140)
        onProgress(48)
        val questions = DemoExamCatalog.buildQuestionsForPaper(paperId)
        dao.insertQuestions(questions)
        delay(160)
        onProgress(85)
        delay(120)
        dao.updatePaper(
            paper.copy(
                isDownloaded = true,
                downloadedAt = System.currentTimeMillis()
            )
        )
        onProgress(100)
    }

    suspend fun removeOfflinePack(paperId: String) {
        val paper = dao.getPaperById(paperId) ?: return
        dao.deleteQuestionsForPaper(paperId)
        dao.updatePaper(
            paper.copy(
                isDownloaded = false,
                downloadedAt = null
            )
        )
    }

    suspend fun getQuestionsForPaper(paperId: String): List<McqQuestionEntity> {
        val existing = dao.getQuestionsForPaper(paperId)
        if (existing.isNotEmpty()) return existing
        val generated = DemoExamCatalog.buildQuestionsForPaper(paperId)
        dao.insertQuestions(generated)
        return generated
    }

    suspend fun toggleBookmark(paperId: String, questionNumber: Int, currentState: Boolean) {
        dao.setQuestionBookmarked(paperId, questionNumber, !currentState)
    }

    suspend fun recordExamAttempt(
        paper: ExamPaperEntity,
        questions: List<McqQuestionEntity>,
        selectedAnswers: Map<Int, Int>,
        timeTakenSeconds: Int
    ): ExamAttemptEntity {
        var correct = 0
        var wrong = 0
        var unattempted = 0
        val encodedBuilder = StringBuilder()

        for (q in questions) {
            val picked = selectedAnswers[q.questionNumber]
            if (picked == null) {
                unattempted++
                encodedBuilder.append("${q.questionNumber}:-1;")
            } else {
                encodedBuilder.append("${q.questionNumber}:$picked;")
                if (picked == q.correctOptionIndex) {
                    correct++
                } else {
                    wrong++
                }
            }
        }

        val totalQ = questions.size.coerceAtLeast(1)
        // Scale to 100 marks (just like "76 / 100" in Test Result screen)
        val scaledScore = ((correct.toFloat() / totalQ.toFloat()) * paper.totalMarks).toInt()
        val attemptedCount = correct + wrong
        val accuracy = if (attemptedCount > 0) {
            ((correct.toFloat() / attemptedCount.toFloat()) * 100f).toInt()
        } else {
            ((correct.toFloat() / totalQ.toFloat()) * 100f).toInt()
        }

        val attempt = ExamAttemptEntity(
            paperId = paper.paperId,
            paperTitle = paper.title,
            board = paper.board,
            categoryId = paper.categoryId,
            totalQuestions = paper.totalQuestionsLabel,
            correctCount = if (totalQ == 20) correct * 5 else correct,
            wrongCount = if (totalQ == 20) wrong * 5 else wrong,
            unattemptedCount = if (totalQ == 20) unattempted * 5 else unattempted,
            scaledScoreOutOf100 = scaledScore,
            accuracyPercent = accuracy,
            timeTakenSeconds = timeTakenSeconds,
            timestamp = System.currentTimeMillis(),
            answersEncoded = encodedBuilder.toString()
        )
        val newId = dao.insertAttempt(attempt)
        dao.updatePaper(
            paper.copy(
                lastScore = scaledScore,
                lastAccuracy = accuracy,
                attemptCount = paper.attemptCount + 1
            )
        )
        return attempt.copy(attemptId = newId)
    }

    suspend fun setThemeMode(mode: AppThemeMode) {
        val current = dao.getPreferences() ?: AppPreferenceEntity()
        dao.savePreferences(current.copy(themeModeName = mode.name))
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        val current = dao.getPreferences() ?: AppPreferenceEntity()
        dao.savePreferences(current.copy(notificationsEnabled = enabled))
    }

    suspend fun setShowOdiaTranslation(show: Boolean) {
        val current = dao.getPreferences() ?: AppPreferenceEntity()
        dao.savePreferences(current.copy(showOdiaTranslation = show))
    }

    suspend fun cycleFontScale(): Float {
        val current = dao.getPreferences() ?: AppPreferenceEntity()
        val nextScale = when {
            current.questionFontScale < 1.05f -> 1.15f
            current.questionFontScale < 1.25f -> 1.30f
            else -> 1.0f
        }
        dao.savePreferences(current.copy(questionFontScale = nextScale))
        return nextScale
    }
}
