package com.example.firstapp.problems

import androidx.compose.foundation.border
import androidx.compose.foundation.focusGroup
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import com.example.firstapp.data.Number
import com.example.firstapp.data.toNumber
import com.example.firstapp.pages.Correct

@Composable
fun Answer(
    onSave: ((Save) -> Correct)? = null,
    retryAmount: UInt? = null,
    excludeVariables: Boolean = false,
    excludeSymbols: Boolean = false,
    maximumAnswerLength: UInt? = null,
) {
    var state by remember { mutableStateOf( TextFieldState() ) }
    var retries by remember { mutableStateOf(retryAmount) }
    var correctAnswer: Boolean? by remember { mutableStateOf(null) }

    var malformedAnswer: Boolean by remember { mutableStateOf(false) }

    var labelText by remember { mutableStateOf("Answer") }

    fun onTrySave() {
        if (excludeVariables && state.text.contains("[a-zA-Z]".toRegex())) {
            labelText = "Answer (Variables not allowed)"
            malformedAnswer = true
            return
        }

        if (excludeSymbols && state.text.subSequence(1..<state.text.length).contains("[+\\-*/^!]".toRegex())) {
            labelText = "Answer (Operands not allowed)"
            malformedAnswer = true
            return
        }

        if ((maximumAnswerLength != null) && (state.text.length > maximumAnswerLength.toLong())) {
            labelText = "Answer (Too long, at most $maximumAnswerLength characters allowed)"
            malformedAnswer = true
            return
        }

        if (correctAnswer != true && retries != 0u) {
            correctAnswer = when {
                onSave != null -> {
                    val save: Save

                    try {
                        save = Save(state.text.toString(), retries)
                    } catch (e: Exception) {
                        labelText = "Answer (${e.message})"
                        malformedAnswer = true
                        state.clearText()
                        return
                    }

                    malformedAnswer = false

                    onSave(save).isCorrect()
                }
                retries != 0u -> null
                else -> false
            }
            retries = retries?.dec()
        }

        if (correctAnswer != true) {
            labelText = "Answer (Wrong)"
            state.clearText()
        }
        else labelText = "Answer"
    }

    fun onKeyEvent(keyEvent: KeyEvent): Boolean {
        if (keyEvent.key == Key.Enter && state.text.isNotEmpty()) {
             onTrySave()
        }

        return false
    }

    Column(
        modifier = Modifier
            .widthIn(min = 120.dp)
            .fillMaxWidth(0.8f)
            .onPreviewKeyEvent { onKeyEvent(it) }
            .focusGroup()
    ) {
        TextField(
            state = state,
            lineLimits = TextFieldLineLimits.SingleLine,

            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .border(2.dp, Color.Gray, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),

            label = { Text(labelText, fontStyle = FontStyle.Italic) },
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
                .copy(keyboardType = if (excludeVariables && excludeSymbols) KeyboardType.DecimalSigned else KeyboardType.Text)
                .copy(capitalization = KeyboardCapitalization.None)
                .copy(showKeyboardOnFocus = true)
                .copy(imeAction = ImeAction.Done)
                .copy(autoCorrectEnabled = false),

            isError = malformedAnswer,

            readOnly = correctAnswer ?: false,
        )
    }
}

data class Save(private val givenAnswer: String, val remainingRetries: UInt?) {
    val answer: Number = givenAnswer.replace(',', '.').toNumber()
}
