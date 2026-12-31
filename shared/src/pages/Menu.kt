package com.example.firstapp.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Menu(
    changeDifficulty: (Difficulty?) -> Unit,
    getCurrentDifficulty: () -> Difficulty?,
    changePage: (OpenPage) -> Unit,
) {
    val totalDifficultySelectorWidth = 400.dp
    val percentHeldBySelect = .44f

    @Composable
    fun DifficultyButton(difficulty: Difficulty) {
        Button(
            onClick = {
                changeDifficulty(if (getCurrentDifficulty() != difficulty) difficulty else null)
            },
            modifier = Modifier
                .width(totalDifficultySelectorWidth * when (getCurrentDifficulty()) {
                    difficulty -> percentHeldBySelect
                    null -> 1f / 3f
                    else -> (1f - percentHeldBySelect) / 2f
                }),
        ) { Text("$difficulty") }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly,
    ) {
        Column(verticalArrangement = Arrangement.Center) {
            Button(onClick = { changePage(OpenPage.ComputeValues) }) {
                Text("Calculate an expression")
            }
        }
        Row(horizontalArrangement = Arrangement.SpaceEvenly) {
            DifficultyButton(Difficulty.Easy)
            Box(Modifier.width(5.dp)) {}
            DifficultyButton(Difficulty.Medium)
            Box(Modifier.width(5.dp)) {}
            DifficultyButton(Difficulty.Hard)
        }
    }
}