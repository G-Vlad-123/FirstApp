package com.example.firstapp

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.firstapp.data.Op
import com.example.firstapp.data.toNumber
import kotlin.random.Random

@Composable
fun ComputeValues(seed: Long, whenCorrect: () -> Unit = {}, whenWrong: () -> Unit = {}) {
    val random = Random(seed)

    var text by remember { mutableStateOf("awaiting") }

    Column {
        Box(Modifier
            .border(2.dp, Color.Black)
            .padding(4.dp)) {
            Text(text)
        }
        Answer(onSave = { save -> text = save.answer.toString(); save.answer.isAproximate(5.toNumber()) }, excludeVariables = false, maximumAnswerLength = 2u)
    }
}