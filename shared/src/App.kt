package com.example.firstapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.firstapp.pages.AnsweredCorrectly
import com.example.firstapp.pages.Correct
import com.example.firstapp.pages.Menu
import com.example.firstapp.pages.OpenPage
import com.example.firstapp.problems.ComputeValues
import com.example.firstapp.pages.Difficulty
import com.example.firstapp.problems.AnalyzeFunction
import com.example.firstapp.problems.FindVariable
import org.jetbrains.compose.reload.DevelopmentEntryPoint
import kotlin.random.Random

@Composable
@Preview
@DevelopmentEntryPoint
fun App() {
    MaterialTheme {
        var seed by remember { mutableStateOf(Random.nextLong()) }
        var openPage by remember { mutableStateOf(OpenPage.Menu) }
        var difficulty: Difficulty? by remember { mutableStateOf(null) }

        val answeredCorrectly by remember { mutableStateOf(AnsweredCorrectly) }

        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            when (openPage) {
                OpenPage.Menu -> Menu(
                    changeDifficulty = { difficulty = it },
                    getCurrentDifficulty = { difficulty },
                    changePage = { openPage = it },
                    answeredCorrectly = answeredCorrectly
                )
                OpenPage.ComputeValues -> ComputeValues(
                    seed = seed,
                    difficulty = difficulty,
                    whenCorrect = {
                        answeredCorrectly.computeValue = Correct.Yes
                        openPage = OpenPage.Menu
                    },
                    whenWrong = {
                        answeredCorrectly.computeValue = Correct.No
                        openPage = OpenPage.Menu
                    },
                )
                OpenPage.FindVariable -> FindVariable(
                    seed = seed,
                    difficulty = difficulty,
                    whenCorrect = {
                        answeredCorrectly.computeValue = Correct.Yes
                        openPage = OpenPage.Menu
                    },
                    whenWrong = {
                        answeredCorrectly.computeValue = Correct.No
                        openPage = OpenPage.Menu
                    },
                )
                OpenPage.AnalyzeFunction -> AnalyzeFunction(
                    seed = seed,
                    difficulty = difficulty,
                    whenCorrect = {
                        answeredCorrectly.computeValue = Correct.Yes
                        openPage = OpenPage.Menu
                    },
                    whenWrong = {
                        answeredCorrectly.computeValue = Correct.No
                        openPage = OpenPage.Menu
                    },
                )
            }
        }
    }
}
