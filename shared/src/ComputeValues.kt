package com.example.firstapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstapp.data.Add
import com.example.firstapp.data.Multiply
import com.example.firstapp.data.nextNumber
import kotlin.random.Random

@Composable
fun ComputeValues(seed: Long, whenCorrect: () -> Unit = {}, whenWrong: () -> Unit = {}) {
    val random = Random(seed)

    val a = random.nextNumber(20.0).floor().times(1.0 / 2.0)
    val b = random.nextNumber(10.0).floor()
    val c = random.nextNumber(10.0).floor()

    // FIXME I never added ignoring parenthesis due to PEMDAS
    // therefore this is a bug where parenthesis never show up!
    val compute = Add(a, Multiply(b, c))

    var text by remember { mutableStateOf("$compute") }

    Column {
        Box(
            Modifier
                .align(Alignment.CenterHorizontally)
        ) {
            Text(text, fontSize = 32.sp, modifier = Modifier.align(Alignment.Center))
        }
        Box(Modifier.height(40.dp)) {}
        Answer(
            onSave = { save -> save.answer.isApproximate(compute) },
            excludeVariables = true,
            excludeSymbols = true,
            maximumAnswerLength = 4u,
            retryAmount = 5u,
        )
    }
}