package com.example.firstapp.problems

import androidx.compose.runtime.Composable
import com.example.firstapp.pages.Difficulty

@Composable
fun FindVariable(
    seed: Long,
    whenCorrect: () -> Unit = {},
    whenWrong: () -> Unit = {},
    difficulty: Difficulty? = null,
) {}
