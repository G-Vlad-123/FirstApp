package com.example.firstapp.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em

@Composable
fun Menu(
    changeDifficulty: (Difficulty?) -> Unit,
    getCurrentDifficulty: () -> Difficulty?,
    changePage: (OpenPage) -> Unit,
    answeredCorrectly: AnsweredCorrectly,
) {
    val totalButtonWidth = 400.dp
    val percentHeldBySelect = .44f
    val buttonSaturation = .9f
    val buttonLightness = .4f

    @Composable
    fun DifficultyButton(difficulty: Difficulty, color: Color) {
        Button(
            onClick = {
                changeDifficulty(if (getCurrentDifficulty() != difficulty) difficulty else null)
            },
            modifier = Modifier
                .width(totalButtonWidth * when (getCurrentDifficulty()) {
                    difficulty -> percentHeldBySelect
                    null -> 1f / 3f
                    else -> (1f - percentHeldBySelect) / 2f
                }),
            colors = ButtonColors(
                containerColor = color,
                contentColor = ButtonDefaults.buttonColors().contentColor,
                disabledContainerColor = color.copy(red = .8f * color.red, green = .8f * color.green, blue = .8f * color.blue),
                disabledContentColor = ButtonDefaults.buttonColors().disabledContentColor,
            ),
        ) { Text("$difficulty") }
    }

    @Composable
    fun ExerciseButton(page: OpenPage, text: String, correct: Correct?) {
        Row(
            modifier = Modifier.width(totalButtonWidth)
        ) {
            Box(modifier = Modifier.width(50.dp)) {
                when (correct) {
                    Correct.Yes -> Text("😀", fontSize = 2.em)
                    Correct.No -> Text("😭", fontSize = 2.em)
                    null -> Text("😐", fontSize = 2.em)
                }
            }
            Button(
                onClick = { if (correct == null) changePage(page) },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(text)
            }
        }
    }

    @Composable
    fun Padding() = Box(Modifier.size(5.dp)) {}

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly,
    ) {
        Text("FirstApp", fontSize = 2.em, fontWeight = FontWeight.Bold)
        Column(verticalArrangement = Arrangement.Center) {
            ExerciseButton(
                page = OpenPage.ComputeValues,
                text = "Calculate an expression",
                correct = answeredCorrectly.computeValue,
            )
            Padding()
            ExerciseButton(
                page = OpenPage.FindVariable,
                text = "Find the value of X",
                correct = answeredCorrectly.findVariable,
            )
            Padding()
            ExerciseButton(
                page = OpenPage.AnalyzeFunction,
                text = "Analyze a function",
                correct = answeredCorrectly.analyzeFunction,
            )
        }
        Row(horizontalArrangement = Arrangement.SpaceEvenly) {
            DifficultyButton(Difficulty.Easy, color = Color.hsl(120f, buttonSaturation, buttonLightness))
            Padding()
            DifficultyButton(Difficulty.Medium, color = Color.hsl(60f, buttonSaturation, buttonLightness))
            Padding()
            DifficultyButton(Difficulty.Hard, color = Color.hsl(0f, buttonSaturation, buttonLightness))
        }
    }
}