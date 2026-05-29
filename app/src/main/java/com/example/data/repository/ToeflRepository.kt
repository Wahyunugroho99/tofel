package com.example.data.repository

import com.example.data.db.Bookmark
import com.example.data.db.CompletedModule
import com.example.data.db.QuizAttempt
import com.example.data.db.ToeflDao
import kotlinx.coroutines.flow.Flow

class ToeflRepository(private val toeflDao: ToeflDao) {
    val completedModules: Flow<List<CompletedModule>> = toeflDao.getAllCompletedModules()
    val quizAttempts: Flow<List<QuizAttempt>> = toeflDao.getAllQuizAttempts()
    val bookmarks: Flow<List<Bookmark>> = toeflDao.getAllBookmarks()

    suspend fun markModuleCompleted(moduleId: Int) {
        toeflDao.markModuleCompleted(CompletedModule(moduleId))
    }

    suspend fun unmarkModuleCompleted(moduleId: Int) {
        toeflDao.unmarkModuleCompleted(moduleId)
    }

    suspend fun saveQuizAttempt(moduleId: Int, score: Int, correctCount: Int, totalCount: Int) {
        toeflDao.saveQuizAttempt(
            QuizAttempt(
                moduleId = moduleId,
                score = score,
                correctCount = correctCount,
                totalCount = totalCount
            )
        )
    }

    suspend fun clearHistory() {
        toeflDao.clearAllHistory()
    }

    suspend fun addBookmark(questionId: Int) {
        toeflDao.addBookmark(Bookmark(questionId))
    }

    suspend fun removeBookmark(questionId: Int) {
        toeflDao.removeBookmark(questionId)
    }

    suspend fun isBookmarked(questionId: Int): Boolean {
        return toeflDao.isBookmarked(questionId)
    }
}
