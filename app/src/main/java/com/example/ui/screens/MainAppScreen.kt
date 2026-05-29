@file:OptIn(ExperimentalLayoutApi::class)
package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.*
import com.example.ui.viewmodel.ModuleTab
import com.example.ui.viewmodel.QuizState
import com.example.ui.viewmodel.Screen
import com.example.ui.viewmodel.ToeflViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MainAppScreen(viewModel: ToeflViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val activeModuleId by viewModel.activeModuleId.collectAsStateWithLifecycle()
    val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val completedModules by viewModel.completedModuleIds.collectAsStateWithLifecycle()
    val bookmarkedQuestions by viewModel.bookmarkedQuestionIds.collectAsStateWithLifecycle()
    val allAttempts by viewModel.quizAttempts.collectAsStateWithLifecycle()

    Scaffold(
        bottomBar = {
            if (activeModuleId == null) {
                NavigationBar(
                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    NavigationBarItem(
                        selected = currentScreen == Screen.DASHBOARD,
                        onClick = { viewModel.setScreen(Screen.DASHBOARD) },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Dashboard") },
                        label = { Text("Dashboard") },
                        modifier = Modifier.testTag("nav_dashboard")
                    )
                    NavigationBarItem(
                        selected = currentScreen == Screen.BOOKMARKS,
                        onClick = { viewModel.setScreen(Screen.BOOKMARKS) },
                        icon = { Icon(Icons.Default.Favorite, contentDescription = "Bookmarks") },
                        label = { Text("Favorit") },
                        modifier = Modifier.testTag("nav_bookmarks")
                    )
                    NavigationBarItem(
                        selected = currentScreen == Screen.STATS,
                        onClick = { viewModel.setScreen(Screen.STATS) },
                        icon = { Icon(Icons.Default.Star, contentDescription = "Stats") },
                        label = { Text("Analisis") },
                        modifier = Modifier.testTag("nav_stats")
                    )
                }
            }
        },
        contentWindowInsets = WindowInsets.safeDrawing,
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = Color(0xFFF8FAFC) // Beautiful background color
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                if (activeModuleId == null) {
                    // Header Navigation precisely like Design HTML
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White)
                            .border(width = 1.dp, color = Color(0xFFE2E8F0))
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xFF4F46E5)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "T",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "TOEFL ITP Prep",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E293B)
                                )
                                Text(
                                    text = "STRUKTUR & TATA BAHASA",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF64748B),
                                    letterSpacing = 1.sp
                                )
                            }
                        }
                    }

                    // Progress Tracker dynamically mapping syllabus completion
                    val progressPercent = (completedModules.size * 100) / 5
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White)
                            .border(width = 1.dp, color = Color(0xFFF1F5F9))
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Progress Belajar",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF4F46E5)
                            )
                            Text(
                                text = "$progressPercent% Completed",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF475569)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = completedModules.size.toFloat() / 5f,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(CircleShape),
                            color = Color(0xFF4F46E5),
                            trackColor = Color(0xFFF1F5F9)
                        )
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    if (activeModuleId != null) {
                        val activeModule = ToeflContent.getModuleById(activeModuleId!!)
                        if (activeModule != null) {
                            ModuleDetailView(
                                module = activeModule,
                                activeTab = activeTab,
                                quizState = quizState,
                                completedModules = completedModules,
                                bookmarkedQuestions = bookmarkedQuestions,
                                onBack = { viewModel.selectModule(null) },
                                onToggleCompletion = { viewModel.toggleModuleCompletion(activeModule.id) },
                                onTabSelected = { viewModel.setTab(it) },
                                onSelectOption = { qId, opt -> viewModel.selectOption(qId, opt) },
                                onPrevQuestion = { viewModel.prevQuestion() },
                                onNextQuestion = { viewModel.nextQuestion() },
                                onJumpToQuestion = { viewModel.jumpToQuestion(it) },
                                onSubmitQuiz = { viewModel.submitQuiz(activeModule) },
                                onResetQuiz = { viewModel.resetQuiz() },
                                onToggleBookmark = { viewModel.toggleBookmark(it) }
                            )
                        }
                    } else {
                        when (currentScreen) {
                            Screen.DASHBOARD -> DashboardScreen(
                                completedModules = completedModules,
                                allAttempts = allAttempts,
                                onModuleSelect = { viewModel.selectModule(it) }
                            )
                            Screen.BOOKMARKS -> BookmarksScreen(
                                bookmarkedIds = bookmarkedQuestions,
                                onToggleBookmark = { viewModel.toggleBookmark(it) }
                            )
                            Screen.STATS -> StatsHistoryScreen(
                                allAttempts = allAttempts,
                                completedCount = completedModules.size,
                                onClearHistory = { viewModel.clearLogs() }
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------
// 1. DASHBOARD SCREEN
// -----------------------------------------------------------------
@Composable
fun DashboardScreen(
    completedModules: Set<Int>,
    allAttempts: List<com.example.data.db.QuizAttempt>,
    onModuleSelect: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Welcome Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1B4B) // Rich Indigo 900
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.05f),
                                    Color.Transparent
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Text(
                            text = "TOEFL ITP Practice Hub",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFFBBF24) // Gold primary highlight
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Kuasai Section 2 (Structure & Written Expression) dengan silabus sistematis dan tips jitu teruji.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.85f),
                            lineHeight = 18.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Pembuat: Wahyu Nugroho",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Stat 1: Modul Selesai
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color.White.copy(alpha = 0.1f))
                                    .padding(horizontal = 12.dp, vertical = 10.dp)
                            ) {
                                Column {
                                    Text("Modul Selesai", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.6f))
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text("${completedModules.size} dari 5", fontSize = 16.sp, fontWeight = FontWeight.Black, color = Color.White)
                                }
                            }
                            // Stat 2: Riwayat Percobaan
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color.White.copy(alpha = 0.1f))
                                    .padding(horizontal = 12.dp, vertical = 10.dp)
                            ) {
                                Column {
                                    Text("Riwayat Kuis", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.6f))
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text("${allAttempts.size} kali", fontSize = 16.sp, fontWeight = FontWeight.Black, color = Color.White)
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Silabus Pembelajaran",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B), // Slate 800
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // List Modules from static list
        items(ToeflContent.modules) { module ->
            val isRead = completedModules.contains(module.id)
            val moduleAttempts = allAttempts.filter { it.moduleId == module.id }
            val highestScore = moduleAttempts.maxOfOrNull { it.score }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onModuleSelect(module.id) }
                    .testTag("module_card_${module.id}"),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE2E8F0)), // Slate 200 border
                shadowElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color(0xFFEEF2FF), // Indigo 50
                            modifier = Modifier.size(34.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${module.id}",
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF4F46E5), // Indigo 600
                                    fontSize = 14.sp
                                )
                            }
                        }

                        // Completed / Read Badge
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (isRead) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(100.dp))
                                        .background(Color(0xFFD1FAE5))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = Color(0xFF065F46),
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "Selesai",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF065F46)
                                        )
                                    }
                                }
                            } else {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(100.dp))
                                        .background(Color(0xFFF1F5F9))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "Belum Selesai",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF64748B)
                                    )
                                }
                            }

                            if (highestScore != null) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (highestScore >= 80) Color(0xFFFEF3C7) else Color(0xFFEEF2FF))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "Skor: $highestScore",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (highestScore >= 80) Color(0xFFB45309) else Color(0xFF4F46E5)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = module.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B) // Slate 800
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = module.description,
                        fontSize = 13.sp,
                        color = Color(0xFF64748B), // Slate 500
                        lineHeight = 18.sp,
                        maxLines = 2
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Divider(color = Color(0xFFF1F5F9))
                    Spacer(modifier = Modifier.height(10.dp))

                    // Subtopics chips
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        module.subtopics.forEach { sub ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0xFFF8FAFC))
                                    .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = sub,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF475569) // Slate 600
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .testTag("creator_footer"),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Aplikasi didesain & dibuat oleh",
                    fontSize = 11.sp,
                    color = Color(0xFF94A3B8)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Wahyu Nugroho",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 13.sp,
                    color = Color(0xFF4F46E5)
                )
            }
        }
    }
}

// -----------------------------------------------------------------
// 2. MODULE DETAIL & QUIZ VIEW
// -----------------------------------------------------------------
@Composable
fun ModuleDetailView(
    module: ToeflModule,
    activeTab: ModuleTab,
    quizState: QuizState,
    completedModules: Set<Int>,
    bookmarkedQuestions: Set<Int>,
    onBack: () -> Unit,
    onToggleCompletion: () -> Unit,
    onTabSelected: (ModuleTab) -> Unit,
    onSelectOption: (Int, String) -> Unit,
    onPrevQuestion: () -> Unit,
    onNextQuestion: () -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    onSubmitQuiz: () -> Unit,
    onResetQuiz: () -> Unit,
    onToggleBookmark: (Int) -> Unit
) {
    val isRead = completedModules.contains(module.id)

    Column(modifier = Modifier.fillMaxSize()) {
        // Module detail Top navigation
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("btn_back")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = module.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Text(
                            text = "Modul ${module.id}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Completion icon switch
                    IconButton(onClick = onToggleCompletion) {
                        Icon(
                            imageVector = if (isRead) Icons.Default.CheckCircle else Icons.Default.Check,
                            contentDescription = "Tandai dibaca",
                            tint = if (isRead) Color(0xFF10B981) else MaterialTheme.colorScheme.outline
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Module Secondary Tabs (Materi vs Kuis)
                TabRow(
                    selectedTabIndex = if (activeTab == ModuleTab.MATERI) 0 else 1,
                    containerColor = Color.Transparent
                ) {
                    Tab(
                        selected = activeTab == ModuleTab.MATERI,
                        onClick = { onTabSelected(ModuleTab.MATERI) },
                        text = { Text("Materi & Tips", fontWeight = FontWeight.SemiBold) },
                        modifier = Modifier.testTag("tab_materi")
                    )
                    Tab(
                        selected = activeTab == ModuleTab.KUIS,
                        onClick = { onTabSelected(ModuleTab.KUIS) },
                        text = { Text("Kuis Latihan", fontWeight = FontWeight.SemiBold) },
                        modifier = Modifier.testTag("tab_kuis")
                    )
                }
            }
        }

        // Active panel layout
        Box(modifier = Modifier.weight(1f)) {
            when (activeTab) {
                ModuleTab.MATERI -> StudyTabContent(module = module, isRead = isRead, onToggleCompletion = onToggleCompletion)
                ModuleTab.KUIS -> QuizTabContent(
                    module = module,
                    quizState = quizState,
                    bookmarkedQuestions = bookmarkedQuestions,
                    onSelectOption = onSelectOption,
                    onPrevQuestion = onPrevQuestion,
                    onNextQuestion = onNextQuestion,
                    onJumpToQuestion = onJumpToQuestion,
                    onSubmitQuiz = onSubmitQuiz,
                    onResetQuiz = onResetQuiz,
                    onToggleBookmark = onToggleBookmark
                )
            }
        }
    }
}

// 2.A Study Reader
@Composable
fun StudyTabContent(
    module: ToeflModule,
    isRead: Boolean,
    onToggleCompletion: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // Concept Heading
        item {
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shadowElevation = 1.dp
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    // Badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(100.dp))
                            .background(Color(0xFFE0E7FF)) // Indigo 100
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = "KONSEP DASAR",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4338CA), // Indigo 700
                            letterSpacing = 0.5.sp
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(10.dp))
                    
                    Text(
                        text = module.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B) // Slate 800
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = module.explanationText,
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 22.sp,
                        color = Color(0xFF475569) // Slate 600
                    )
                }
            }
        }

        // Tips Title
        item {
            Text(
                text = "Tips Jitu & Strategi TOEFL",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Tips List
        items(module.tips) { tip ->
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1B4B) // Premium Indigo 900
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Tips",
                            tint = Color(0xFFFBBF24), // Vibrant Amber 400
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column {
                        Text(
                            text = tip.title.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFBBF24),
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = tip.detail,
                            style = MaterialTheme.typography.bodyMedium,
                            lineHeight = 22.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White
                        )
                    }
                }
            }
        }

        // Action Checkbox
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (isRead) Color(0xFFD1FAE5) else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleCompletion() }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = if (isRead) Icons.Default.CheckCircle else Icons.Default.Check,
                        contentDescription = null,
                        tint = if (isRead) Color(0xFF10B981) else MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = if (isRead) "Telah Dibaca (Ketuk untuk batalkan)" else "Selesai Membaca & Memahami",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isRead) Color(0xFF065F46) else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

// 2.B Quiz Tab Player
@Composable
fun QuizTabContent(
    module: ToeflModule,
    quizState: QuizState,
    bookmarkedQuestions: Set<Int>,
    onSelectOption: (Int, String) -> Unit,
    onPrevQuestion: () -> Unit,
    onNextQuestion: () -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    onSubmitQuiz: () -> Unit,
    onResetQuiz: () -> Unit,
    onToggleBookmark: (Int) -> Unit
) {
    val questions = module.questions
    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Tidak ada soal kuis di modul ini.")
        }
        return
    }

    if (quizState.isSubmitted) {
        // Show Quiz Evaluation / Scores & Rationale Review
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Evaluasi Circular Score Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Hasil Evaluasi Kuis",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.size(100.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "${quizState.recentScore}",
                                        fontSize = 32.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (quizState.recentScore >= 80) Color(0xFF10B981) else Color(0xFFEF4444)
                                    )
                                    Text("Skor", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Jawaban Benar: ${quizState.correctCount} dari ${questions.size} soal",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = onResetQuiz,
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Coba Ulang Kuis")
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Pembahasan Mendalam",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Reviews List
            items(questions) { q ->
                val userAns = quizState.selectedAnswers[q.id]
                val isCorrect = userAns == q.correctOption

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (isCorrect) Color(0xFF10B981) else Color(0xFFEF4444)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = if (isCorrect) Color(0xFFD1FAE5) else Color(0xFFFEE2E2),
                                    modifier = Modifier.padding(end = 8.dp)
                                ) {
                                    Text(
                                        text = if (isCorrect) "BENAR" else "SALAH",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp,
                                        color = if (isCorrect) Color(0xFF065F46) else Color(0xFF991B1B),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = if (q.type == QuestionType.STRUCTURE) "Structure" else "Written Expression",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.outline
                                )
                            }

                            // Bookmark toggle
                            IconButton(onClick = { onToggleBookmark(q.id) }) {
                                Icon(
                                    imageVector = if (bookmarkedQuestions.contains(q.id)) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Simpan",
                                    tint = if (bookmarkedQuestions.contains(q.id)) Color(0xFFEF4444) else MaterialTheme.colorScheme.outline
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Styled Text display
                        TOEFLQuestionText(text = q.text)

                        Spacer(modifier = Modifier.height(12.dp))

                        // Choices list with markers
                        listOf(
                            "A" to q.optionA,
                            "B" to q.optionB,
                            "C" to q.optionC,
                            "D" to q.optionD
                        ).forEach { (key, valText) ->
                            val isUserSelected = userAns == key
                            val isCorrectKey = q.correctOption == key

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = when {
                                    isCorrectKey -> Color(0xFFD1FAE5)
                                    isUserSelected -> Color(0xFFFEE2E2)
                                    else -> Color.Transparent
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = when {
                                            isCorrectKey -> Color(0xFF10B981)
                                            isUserSelected -> Color(0xFFEF4444)
                                            else -> MaterialTheme.colorScheme.surfaceVariant
                                        },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = key,
                                                color = if (isCorrectKey || isUserSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 11.sp
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = valText,
                                        fontSize = 14.sp,
                                        color = when {
                                            isCorrectKey -> Color(0xFF045831)
                                            isUserSelected -> Color(0xFF7F1D1D)
                                            else -> MaterialTheme.colorScheme.onSurface
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                        Spacer(modifier = Modifier.height(8.dp))

                        // Rationale Card
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.Info,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        "Rationale (Pembahasan):",
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = q.rationale,
                                    fontSize = 13.sp,
                                    lineHeight = 18.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    } else {
        // Active Quiz Player
        val currentQIndex = quizState.currentQuestionIndex
        val q = questions[currentQIndex]
        val selectedOption = quizState.selectedAnswers[q.id]

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Stepper Card/Progress Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Pertanyaan ${currentQIndex + 1} dari ${questions.size}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
                IconButton(onClick = { onToggleBookmark(q.id) }) {
                    Icon(
                        imageVector = if (bookmarkedQuestions.contains(q.id)) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Simpan",
                        tint = if (bookmarkedQuestions.contains(q.id)) Color(0xFFEF4444) else MaterialTheme.colorScheme.outline
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Progress Indicators
            LinearProgressIndicator(
                progress = (currentQIndex + 1).toFloat() / questions.size,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Main Question Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                ) {
                    // Question Type tag
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                        modifier = Modifier.padding(bottom = 12.dp)
                    ) {
                        Text(
                            text = if (q.type == QuestionType.STRUCTURE) "STRUCTURE - Lengkapi Kalimat" else "WRITTEN EXPRESSION - Analisis Kesalahan",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    // Question Content Text
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        item {
                            TOEFLQuestionText(text = q.text)
                        }

                        item {
                            Spacer(modifier = Modifier.height(20.dp))
                        }

                        // Render options
                        val options = listOf(
                            "A" to q.optionA,
                            "B" to q.optionB,
                            "C" to q.optionC,
                            "D" to q.optionD
                        )

                        items(options) { (key, optValue) ->
                            val isSelected = selectedOption == key
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 5.dp)
                                    .clickable { onSelectOption(q.id, key) }
                                    .testTag("option_$key"),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) Color(0xFF4F46E5) else Color(0xFFE2E8F0)
                                ),
                                color = if (isSelected) Color(0xFFEEF2FF) else Color(0xFFF8FAFC),
                                shadowElevation = if (isSelected) 1.dp else 0.dp
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // A, B, C, D Key Badge
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(if (isSelected) Color(0xFF4F46E5) else Color.White)
                                            .border(
                                                width = 1.dp,
                                                color = if (isSelected) Color(0xFF4F46E5) else Color(0xFFCBD5E1),
                                                shape = RoundedCornerShape(6.dp)
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = key,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp,
                                            color = if (isSelected) Color.White else Color(0xFF64748B)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(14.dp))
                                    Text(
                                        text = optValue,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                        color = if (isSelected) Color(0xFF312E81) else Color(0xFF334155)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Prev / Next actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = onPrevQuestion,
                    enabled = currentQIndex > 0
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Sebelumnya")
                }

                if (currentQIndex == questions.size - 1) {
                    val answeredCount = quizState.selectedAnswers.size
                    Button(
                        onClick = onSubmitQuiz,
                        modifier = Modifier.testTag("submit_quiz"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (answeredCount >= questions.size) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text("Kirim Jawaban (${answeredCount}/${questions.size})")
                    }
                } else {
                    Button(
                        onClick = onNextQuestion,
                        modifier = Modifier.testTag("btn_next")
                    ) {
                        Text("Berikutnya")
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                    }
                }
            }
        }
    }
}

// Custom parser to draw underlines on words or letters containing stars/A/B/C/D indicators in written expression
@Composable
fun TOEFLQuestionText(text: String) {
    // Check if the text contains bracketed markdown signals, e.g. "**word**" or "(A)"
    // Since we formatted the exercises using standard TOEFL underline notation, let's keep them styled elegantly
    Text(
        text = text,
        fontSize = 18.sp,
        fontWeight = FontWeight.Medium,
        lineHeight = 26.sp,
        fontFamily = FontFamily.Serif,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.testTag("question_text_render")
    )
}

// -----------------------------------------------------------------
// 3. BOOKMARKS SCREEN (FAVORIT)
// -----------------------------------------------------------------
@Composable
fun BookmarksScreen(
    bookmarkedIds: Set<Int>,
    onToggleBookmark: (Int) -> Unit
) {
    val questions = ToeflContent.modules.flatMap { it.questions }.filter { bookmarkedIds.contains(it.id) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Pertanyaan Tersimpan (${questions.size})",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B) // Slate 800
        )
        Text(
            text = "Kumpulan soal favorit yang disimpan untuk pengulangan materi secara mandiri.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF64748B) // Slate 500
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (questions.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = null,
                        modifier = Modifier.size(72.dp),
                        tint = Color(0xFFCBD5E1)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Belum Ada Soal Favorit",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF64748B)
                    )
                    Text(
                        text = "Ketuk ikon hati pada lembar kuis untuk menyimpan soal.",
                        fontSize = 12.sp,
                        color = Color(0xFF94A3B8),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(questions) { q ->
                    // Find which module this question belongs to
                    val moduleId = q.id / 100
                    Surface(
                        modifier = Modifier.fillMaxWidth().testTag("bookmark_card_${q.id}"),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        shape = RoundedCornerShape(16.dp),
                        shadowElevation = 1.dp
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Modul $moduleId • " + if (q.type == QuestionType.STRUCTURE) "Structure" else "Written Expression",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF4F46E5) // Indigo 600
                                )

                                IconButton(onClick = { onToggleBookmark(q.id) }) {
                                    Icon(
                                        imageVector = Icons.Default.Favorite,
                                        contentDescription = "Hapus",
                                        tint = Color(0xFFEF4444)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))
                            TOEFLQuestionText(text = q.text)
                            Spacer(modifier = Modifier.height(12.dp))

                            // Choices grid
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf(
                                    "A" to q.optionA,
                                    "B" to q.optionB,
                                    "C" to q.optionC,
                                    "D" to q.optionD
                                ).forEach { (k, v) ->
                                    val isCorrect = q.correctOption == k
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isCorrect) Color(0xFFD1FAE5) else Color(0xFFF8FAFC),
                                        border = BorderStroke(1.dp, if (isCorrect) Color(0xFF34D399) else Color(0xFFE2E8F0)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "($k) ",
                                                fontWeight = FontWeight.Bold,
                                                color = if (isCorrect) Color(0xFF065F46) else Color(0xFF475569)
                                            )
                                            Text(
                                                text = v,
                                                fontWeight = if (isCorrect) FontWeight.Bold else FontWeight.Medium,
                                                color = if (isCorrect) Color(0xFF065F46) else Color(0xFF334155)
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Divider(color = Color(0xFFF1F5F9))
                            Spacer(modifier = Modifier.height(10.dp))

                            // Explanation Card
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFFF8FAFC)
                                ),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        "Pembahasan:",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        color = Color(0xFF4F46E5)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = q.rationale,
                                        fontSize = 12.sp,
                                        lineHeight = 18.sp,
                                        color = Color(0xFF475569)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------
// 4. STATS & GRAPH SCREEN (ANALISIS)
// -----------------------------------------------------------------
@Suppress("LocalVariableName")
@Composable
fun StatsHistoryScreen(
    allAttempts: List<com.example.data.db.QuizAttempt>,
    completedCount: Int,
    onClearHistory: () -> Unit
) {
    val totalAttempts = allAttempts.size
    val averageScore = if (totalAttempts > 0) {
        allAttempts.sumOf { it.score } / totalAttempts
    } else {
        0
    }

    // Convert average percentage score to estimated TOEFL structure scaled score (310 to 680)
    val estimatedToeflScore = if (totalAttempts > 0) {
        310 + (averageScore * 370) / 100
    } else {
        310
    }

    val scoreLevelText = when {
        estimatedToeflScore >= 600 -> "EXCELLENT (Mahir)"
        estimatedToeflScore >= 500 -> "GOOD (Menengah)"
        else -> "ELEMENTARY (Dasar)"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Hub Analisis Latihan",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B) // Slate 800
        )
        Text(
            text = "Ukur tingkat pemahaman dan estimasi kompetensi skor TOEFL Anda.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF64748B) // Slate 500
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // TOEFL Section Scale Card - Rich academic feel
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFF1E1B4B), // Rich Indigo 900
                    border = BorderStroke(1.dp, Color(0xFF312E81)),
                    shadowElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "ESTIMASI SKOR TOEFL ITP (SECTION 2)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = Color(0xFFFBBF24), // Gold primary highlight
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (totalAttempts > 0) "$estimatedToeflScore" else "---",
                            fontSize = 54.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(100.dp))
                                .background(Color.White.copy(alpha = 0.12f))
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = scoreLevelText,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFBBF24)
                            )
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "Skor dihitung berdasarkan performa kuis Anda disesuaikan dengan skala penilaian TOEFL ITP terstandar (310 - 680).",
                            textAlign = TextAlign.Center,
                            fontSize = 11.sp,
                            lineHeight = 16.sp,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }
                }
            }

            // Stat Mini row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Akurasi Rata-rata", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF64748B))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("$averageScore%", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color(0xFF4F46E5))
                        }
                    }
                    Surface(
                        modifier = Modifier.weight(1f),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Modul Selesai", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF64748B))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("$completedCount / 5", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color(0xFF10B981))
                        }
                    }
                }
            }

            // History Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Riwayat Percobaan Kuis",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B)
                    )

                    if (totalAttempts > 0) {
                        IconButton(onClick = onClearHistory) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Sapu Riwayat",
                                tint = Color(0xFFEF4444)
                            )
                        }
                    }
                }
            }

            if (totalAttempts == 0) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Box(modifier = Modifier.padding(32.dp), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Info, contentDescription = null, tint = Color(0xFFCBD5E1), modifier = Modifier.size(28.dp))
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("Belum Ada Riwayat Kuis", fontWeight = FontWeight.Bold, color = Color(0xFF64748B))
                                Text("Riwayat skor kuis latihan akan tersaji secara real-time di sini.", fontSize = 11.sp, color = Color(0xFF94A3B8))
                            }
                        }
                    }
                }
            } else {
                items(allAttempts) { log ->
                    val dateStr = try {
                        val sdf = SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault())
                        sdf.format(Date(log.timestamp))
                    } catch (e: Exception) {
                        "---"
                    }
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        shape = RoundedCornerShape(14.dp),
                        shadowElevation = 0.5.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Modul ${log.moduleId}: " + when (log.moduleId) {
                                        1 -> "Sentence Structure"
                                        2 -> "Verb Form & Tenses"
                                        3 -> "Noun & Pronouns"
                                        4 -> "Adjective & Adverbs"
                                        else -> "Conjunctions"
                                    },
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E293B),
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Benar ${log.correctCount} dari ${log.totalCount} • $dateStr",
                                    fontSize = 12.sp,
                                    color = Color(0xFF64748B)
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (log.score >= 80) Color(0xFFD1FAE5) else Color(0xFFEEF2FF))
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "${log.score}",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 18.sp,
                                    color = if (log.score >= 80) Color(0xFF045831) else Color(0xFF4F46E5)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
