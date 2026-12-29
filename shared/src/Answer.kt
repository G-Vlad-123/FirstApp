package com.example.firstapp

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import com.example.firstapp.data.Number
import com.example.firstapp.data.toNumber

@Composable
fun Answer(onSave: ((Save) -> Boolean)? = null, retryAmount: UInt? = null) {
    var state by remember { mutableStateOf( TextFieldState() ) }
    var retries by remember { mutableStateOf(retryAmount) }
    var correctAnswer: Boolean? by remember { mutableStateOf(null) }

    Column(modifier = Modifier
        .widthIn(min = 120.dp)
        .fillMaxWidth(0.8f)) {
        TextField(
            state,
            label = { Text("Answer", fontStyle = FontStyle.Italic) },
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .border(2.dp, Color.Gray, shape = RoundedCornerShape(12.dp)),
            labelPosition = TextFieldLabelPosition.Inside(isAlwaysMinimized = true),
            shape = RoundedCornerShape(12.dp),
            trailingIcon = {
                Button(
                    onClick = {
                        if (correctAnswer != true && retries != 0u) {
                            correctAnswer = when {
                                onSave != null && onSave(Save(state.text.toString(), retries)) -> true
                                retries != 0u -> null
                                else -> false
                            }
                            retries = retries?.dec()
                        }

                        if (correctAnswer != true) {
                            state.clearText()
                        }
                    },
                    modifier = Modifier.padding(4.dp),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                        if (correctAnswer ?: false) {
                            Text("✓✓✓", fontWeight = FontWeight.Bold)
                        }
                        else {
                            Text("Save")
                            if (retries != null) Text("Remaining amount: $retries", fontSize = TextUnit(10f, TextUnitType.Sp))
                        }
                    }
                }
            }
        )
    }
}

data class Save(private val givenAnswer: String, val remainingRetries: UInt?) {
    val answer: Number = try { givenAnswer.toNumber() } catch (e: Exception) { println("exception: $e"); 0.toNumber() }

    init {
        println("answer: ${answer.toDouble()}")
    }
}
