package com.example.firstapp

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import com.example.firstapp.data.Number
import com.example.firstapp.data.toNumber
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.until
import kotlin.time.Clock
import kotlin.time.Instant

@Composable
fun Answer(onSave: ((Save) -> Boolean)? = null, retryAmount: UInt? = null, excludeVariables: Boolean = false) {
    var state by remember { mutableStateOf( TextFieldState() ) }
    var retries by remember { mutableStateOf(retryAmount) }
    var correctAnswer: Boolean? by remember { mutableStateOf(null) }

    var sinceMalformedAnswer: Instant? by remember { mutableStateOf(null) }

    fun onTrySave() {
        if (correctAnswer != true && retries != 0u) {
            correctAnswer = when {
                onSave != null -> {
                    val save: Save

                    try {
                        save = Save(state.text.toString(), retries)
                    } catch (_: Exception) {
                        sinceMalformedAnswer = Clock.System.now()
                        return
                    }

                    sinceMalformedAnswer = null
                    onSave(save)
                }
                retries != 0u -> null
                else -> false
            }
            retries = retries?.dec()
        }

        if (correctAnswer != true) {
            state.clearText()
        }
    }

    fun onKeyEvent(keyEvent: KeyEvent): Boolean {
        when (keyEvent.key) {
            Key.Spacebar -> return true
            Key.Enter -> onTrySave()
        }

        return false
    }

    Column(
        modifier = Modifier
            .widthIn(min = 120.dp)
            .fillMaxWidth(0.8f)
            .onPreviewKeyEvent { onKeyEvent(it) }
    ) {
        TextField(
            state = state,
            lineLimits = TextFieldLineLimits.SingleLine,

            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .border(2.dp, Color.Gray, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),

            label = { Text("Answer", fontStyle = FontStyle.Italic) },
            labelPosition = TextFieldLabelPosition.Inside(isAlwaysMinimized = true),

            trailingIcon = {
                Button(
                    onClick = { onTrySave() },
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
            },
            keyboardOptions = KeyboardOptions()
                .copy(capitalization = KeyboardCapitalization.None)
                .copy(autoCorrectEnabled = false)
                .copy(keyboardType = if (excludeVariables) KeyboardType.Number else KeyboardType.Text),

            isError = if (sinceMalformedAnswer != null) sinceMalformedAnswer!!.until(other = Clock.System.now(), unit = DateTimeUnit.MILLISECOND) < 100L else false,
        )
    }
}

data class Save(private val givenAnswer: String, val remainingRetries: UInt?) {
    val answer: Number = givenAnswer.toNumber()
}
