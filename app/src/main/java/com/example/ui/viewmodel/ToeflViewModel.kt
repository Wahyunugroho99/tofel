package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.Question
import com.example.data.ToeflContent
import com.example.data.ToeflModule
import com.example.data.repository.ToeflRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class Screen {
    DASHBOARD, BOOKMARKS, STATS
}

enum class ModuleTab {
    MATERI, KUIS
}

data class QuizState(
    val currentQuestionIndex: Int = 0,
    val selectedAnswers: Map<Int, String> = emptyMap(), // Question ID -> Selected Option ("A", "B", "C", "D")
    val isSubmitted: Boolean = false,
    val recentScore: Int = 0,
    val correctCount: Int = 0
)

class ToeflViewModel(private val repository: ToeflRepository) : ViewModel() {

    // Main navigation screen
    private val _currentScreen = MutableStateFlow(Screen.DASHBOARD)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    // Active module selection (null means homepage)
    private val _activeModuleId = MutableStateFlow<Int?>(null)
    val activeModuleId: StateFlow<Int?> = _activeModuleId.asStateFlow()

    // Sub-tab within an active module
    private val _activeTab = MutableStateFlow(ModuleTab.MATERI)
    val activeTab: StateFlow<ModuleTab> = _activeTab.asStateFlow()

    // Quiz progress state
    private val _quizState = MutableStateFlow(QuizState())
    val quizState: StateFlow<QuizState> = _quizState.asStateFlow()

    // DB: Completed Module IDs
    val completedModuleIds: StateFlow<Set<Int>> = repository.completedModules
        .map { list -> list.map { it.moduleId }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    // DB: Bookmarked Question IDs
    val bookmarkedQuestionIds: StateFlow<Set<Int>> = repository.bookmarks
        .map { list -> list.map { it.questionId }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    // DB: Quiz history
    val quizAttempts = repository.quizAttempts.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    // Select Main Navigation Screen
    fun setScreen(screen: Screen) {
        _currentScreen.value = screen
        // Automatically close active module when leaving Dashboard screen
        if (screen != Screen.DASHBOARD) {
            _activeModuleId.value = null
        }
    }

    // Set Active Module
    fun selectModule(moduleId: Int?) {
        _activeModuleId.value = moduleId
        _activeTab.value = ModuleTab.MATERI // Reset to reading tab
        resetQuiz()
    }

    // Toggle Tab in Module
    fun setTab(tab: ModuleTab) {
        _activeTab.value = tab
    }

    // Bookmarking logic
    fun toggleBookmark(questionId: Int) {
        viewModelScope.launch {
            val currentBookmarks = bookmarkedQuestionIds.value
            if (currentBookmarks.contains(questionId)) {
                repository.removeBookmark(questionId)
            } else {
                repository.addBookmark(questionId)
            }
        }
    }

    // Toggle reading done status for the active module
    fun toggleModuleCompletion(moduleId: Int) {
        viewModelScope.launch {
            val currentCompleted = completedModuleIds.value
            if (currentCompleted.contains(moduleId)) {
                repository.unmarkModuleCompleted(moduleId)
            } else {
                repository.markModuleCompleted(moduleId)
            }
        }
    }

    // Save a question alternative selection
    fun selectOption(questionId: Int, option: String) {
        val currentAnswers = _quizState.value.selectedAnswers.toMutableMap()
        currentAnswers[questionId] = option
        _quizState.value = _quizState.value.copy(selectedAnswers = currentAnswers)
    }

    // Navigation in questions
    fun nextQuestion() {
        val state = _quizState.value
        _quizState.value = state.copy(currentQuestionIndex = state.currentQuestionIndex + 1)
    }

    fun prevQuestion() {
        val state = _quizState.value
        if (state.currentQuestionIndex > 0) {
            _quizState.value = state.copy(currentQuestionIndex = state.currentQuestionIndex - 1)
        }
    }

    fun jumpToQuestion(index: Int) {
        _quizState.value = _quizState.value.copy(currentQuestionIndex = index)
    }

    // Submit finished quiz
    fun submitQuiz(module: ToeflModule) {
        val state = _quizState.value
        if (state.isSubmitted) return

        var correctAnswers = 0
        val questions = module.questions
        for (q in questions) {
            val userAns = state.selectedAnswers[q.id]
            if (userAns == q.correctOption) {
                correctAnswers++
            }
        }

        val totalQuestions = questions.size
        val computedScore = if (totalQuestions > 0) {
            (correctAnswers * 100) / totalQuestions
        } else {
            0
        }

        _quizState.value = state.copy(
            isSubmitted = true,
            recentScore = computedScore,
            correctCount = correctAnswers
        )

        // Save attempt to Room
        viewModelScope.launch {
            repository.saveQuizAttempt(
                moduleId = module.id,
                score = computedScore,
                correctCount = correctAnswers,
                totalCount = totalQuestions
            )
            // Auto complete module after a good attempt
            if (computedScore >= 60) {
                repository.markModuleCompleted(module.id)
            }
        }
    }

    // Restart/reset active quiz progress
    fun resetQuiz() {
        _quizState.value = QuizState()
    }

    // Clear history logs
    fun clearLogs() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }
}

class ToeflViewModelFactory(private val repository: ToeflRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ToeflViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ToeflViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
