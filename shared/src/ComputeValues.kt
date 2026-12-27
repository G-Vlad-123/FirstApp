package com.example.firstapp

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.firstapp.data.Op
import kotlin.random.Random

@Composable
fun ComputeValues(seed: Long, whenCorrect: () -> Unit = {}, whenWrong: () -> Unit = {}) {
    val random = Random(seed)

    val a: Double = random.nextDouble()
    val b: Double = random.nextDouble()
    val op: Op = when (random.nextDouble()) {
        else -> Op.ADD
    }

    Column {
        Box(Modifier.border(2.dp, Color.Black).padding(4.dp)) {
            Text("$a ${op.display} $b")
        }
        Answer(onSave = { save -> save.remainingRetries == 2u }, retryAmount = 5u)
    }
}