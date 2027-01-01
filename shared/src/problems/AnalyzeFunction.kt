package com.example.firstapp.problems

import androidx.compose.runtime.Composable
import com.example.firstapp.pages.Difficulty

@Composable
fun AnalyzeFunction(
    seed: Long,
    whenCorrect: () -> Unit = {},
    whenWrong: () -> Unit = {},
    difficulty: Difficulty? = null,
) {}
