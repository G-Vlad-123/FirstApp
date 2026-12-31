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
import com.example.firstapp.data.Number
import com.example.firstapp.data.*
import kotlin.random.Random

@Composable
fun ComputeValues(seed: Long, whenCorrect: () -> Unit = {}, whenWrong: () -> Unit = {}, difficulty: Difficulty? = null) {
    val random = Random(seed)

    val equation = Equations
        .entries
        .filter { difficulty == null || it.difficulty == difficulty }
        .random(random)

    val compute = equation.getEquation(random)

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
            maximumAnswerLength = 6u,
            retryAmount = 5u,
        )
    }
}

private enum class Equations(val difficulty: Difficulty) {
    AddAndMultiply(Difficulty.Easy),
    AddFractions(Difficulty.Easy),
    MultiplyFractions(Difficulty.Easy),
    SimplifyMultiplications(Difficulty.Medium),
    Floor(Difficulty.Medium),
    Pow(Difficulty.Medium),
    ;

    fun getEquation(random: Random): Number {
        fun Random.nextInteger(from: Int, until: Int) =
            nextNumber(from.toDouble(), until.toDouble()).floor()

        fun simpleFraction(): Fraction {
            val numerator = random.nextInteger(-15, 16)
            val denominator = arrayOf(
                1.toNumber(),
                2.toNumber(),
                4.toNumber(),
                5.toNumber(),
                8.toNumber(),
                10.toNumber(),
            ).random()
            val scalar = random.nextInteger(1, 10)
            return Fraction(numerator * scalar, denominator * scalar)
        }

        return when (this) {
            AddAndMultiply -> {
                var ret = Add()
                for (_ in 1..random.nextInt(2, 4)) {
                    when (random.nextDouble()) {
                        in 0.0..0.5 -> ret += random.nextInteger(1, 21)
                        in 0.5..0.9 -> ret += Multiply(
                            random.nextInteger(1, 21),
                            random.nextInteger(1, 21),
                        )
                        in 0.9..1.0 -> ret += Multiply(
                            random.nextInteger(1, 21),
                            random.nextInteger(1, 21),
                            random.nextInteger(1, 21),
                        )
                    }
                }
                ret
            }

            AddFractions -> {
                Add(simpleFraction(), simpleFraction())
            }

            MultiplyFractions -> {
                Multiply(simpleFraction(), simpleFraction())
            }

            SimplifyMultiplications -> TODO()
            Floor -> TODO()
            Pow -> TODO()
        }
    }
}