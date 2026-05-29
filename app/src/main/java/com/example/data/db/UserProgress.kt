package com.example.data.db

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "completed_modules")
data class CompletedModule(
    @PrimaryKey val moduleId: Int,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttempt(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val moduleId: Int,
    val score: Int, // Out of 100
    val correctCount: Int,
    val totalCount: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class Bookmark(
    @PrimaryKey val questionId: Int,
    val savedAt: Long = System.currentTimeMillis()
)

@Dao
interface ToeflDao {
    // Modules Completed
    @Query("SELECT * FROM completed_modules")
    fun getAllCompletedModules(): Flow<List<CompletedModule>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markModuleCompleted(completedModule: CompletedModule)

    @Query("DELETE FROM completed_modules WHERE moduleId = :moduleId")
    suspend fun unmarkModuleCompleted(moduleId: Int)

    // Quiz Attempts
    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun getAllQuizAttempts(): Flow<List<QuizAttempt>>

    @Query("SELECT * FROM quiz_attempts WHERE moduleId = :moduleId ORDER BY timestamp DESC")
    fun getQuizAttemptsForModule(moduleId: Int): Flow<List<QuizAttempt>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveQuizAttempt(attempt: QuizAttempt)

    @Query("DELETE FROM quiz_attempts")
    suspend fun clearAllHistory()

    // Bookmarks
    @Query("SELECT * FROM bookmarks")
    fun getAllBookmarks(): Flow<List<Bookmark>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addBookmark(bookmark: Bookmark)

    @Query("DELETE FROM bookmarks WHERE questionId = :questionId")
    suspend fun removeBookmark(questionId: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE questionId = :questionId)")
    suspend fun isBookmarked(questionId: Int): Boolean
}

@Database(entities = [CompletedModule::class, QuizAttempt::class, Bookmark::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun toeflDao(): ToeflDao
}
