package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ExamDao {
    @Query("SELECT * FROM exam_papers ORDER BY paperId ASC")
    fun observeAllPapers(): Flow<List<ExamPaperEntity>>

    @Query("SELECT * FROM exam_papers WHERE paperId = :paperId LIMIT 1")
    suspend fun getPaperById(paperId: String): ExamPaperEntity?

    @Query("SELECT COUNT(*) FROM exam_papers")
    suspend fun getPaperCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPapers(papers: List<ExamPaperEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPapersIfMissing(papers: List<ExamPaperEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updatePaper(paper: ExamPaperEntity)

    @Query("SELECT * FROM mcq_questions WHERE paperId = :paperId ORDER BY questionNumber ASC")
    fun observeQuestionsForPaper(paperId: String): Flow<List<McqQuestionEntity>>

    @Query("SELECT * FROM mcq_questions WHERE paperId = :paperId ORDER BY questionNumber ASC")
    suspend fun getQuestionsForPaper(paperId: String): List<McqQuestionEntity>

    @Query("SELECT * FROM mcq_questions WHERE isBookmarked = 1 ORDER BY paperId, questionNumber ASC")
    fun observeBookmarkedQuestions(): Flow<List<McqQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<McqQuestionEntity>)

    @Query("DELETE FROM mcq_questions WHERE paperId = :paperId")
    suspend fun deleteQuestionsForPaper(paperId: String)

    @Query("UPDATE mcq_questions SET isBookmarked = :bookmarked WHERE paperId = :paperId AND questionNumber = :questionNumber")
    suspend fun setQuestionBookmarked(paperId: String, questionNumber: Int, bookmarked: Boolean)

    @Query("SELECT * FROM exam_attempts ORDER BY timestamp DESC")
    fun observeAllAttempts(): Flow<List<ExamAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: ExamAttemptEntity): Long

    @Query("SELECT * FROM app_preferences WHERE id = 1 LIMIT 1")
    fun observePreferences(): Flow<AppPreferenceEntity?>

    @Query("SELECT * FROM app_preferences WHERE id = 1 LIMIT 1")
    suspend fun getPreferences(): AppPreferenceEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePreferences(pref: AppPreferenceEntity)
}
