package com.example.firstapp

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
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
import androidx.compose.ui.layout.layout
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.constrainWidth
import androidx.compose.ui.unit.dp

@Composable
fun Answer(onSave: ((Save) -> Boolean)? = null, retryAmount: UInt? = null) {
    var state by remember { mutableStateOf( TextFieldState() ) }
    var retries by remember { mutableStateOf(retryAmount) }
    var correctAnswer: Boolean? by remember { mutableStateOf(null) }

    Column(modifier = Modifier.widthIn(min = 120.dp).fillMaxWidth(0.8f)) {
        TextField(
            state,
            label = { Text("Answer", fontStyle = FontStyle.Italic) },
            modifier = Modifier.fillMaxWidth().height(80.dp).border(2.dp, Color.Gray, shape = RoundedCornerShape(12.dp)),
            labelPosition = TextFieldLabelPosition.Inside(isAlwaysMinimized = true),
            shape = RoundedCornerShape(12.dp),
            trailingIcon = {
                Button(
                    onClick = {
                        if (retries != 0u) {
                            correctAnswer = when {
                                onSave != null && onSave(Save(state.toString(), retries)) -> true
                                retries != 0u -> null
                                else -> false
                            }
                            retries = retries?.dec()
                        }
                    },
                    modifier = Modifier.padding(4.dp),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Save")
                        if (retries != null) Text("Remaining amount: $retries", fontSize = TextUnit(10f, TextUnitType.Sp))
                    }
                }
            }
        )
    }
}

data class Save(val givenAnswer: String, val retriesRemaining: UInt?) {
    val answer: Number

    init {
        answer = Number(givenAnswer.toInt())
    }
}
