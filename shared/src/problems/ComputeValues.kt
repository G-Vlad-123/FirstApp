package com.example.firstapp.problems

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
import com.example.firstapp.pages.Correct.Companion.toCorrect
import com.example.firstapp.pages.Difficulty
import kotlin.random.Random

@Composable
fun ComputeValues(
    seed: Long,
    whenCorrect: () -> Unit = {},
    whenWrong: () -> Unit = {},
    difficulty: Difficulty? = null,
) {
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
            onSave = { save ->
                val answer = save.answer.isApproximate(compute)
                if (answer) whenCorrect()
                else if (save.remainingRetries == 1u) whenWrong()
                answer.toCorrect()
            },
            excludeVariables = true,
            excludeSymbols = true,
            maximumAnswerLength = 8u,
            retryAmount = 5u,
        )
    }
}

private enum class Equations(val difficulty: Difficulty) {
    AddAndMultiply(Difficulty.Easy),
    AddFractions(Difficulty.Easy),
    MultiplyFractions(Difficulty.Easy),
    FloorIncluded(Difficulty.Medium),
    PowIncluded(Difficulty.Medium),
    All(Difficulty.Hard),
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
            val scalar = random.nextInteger(2, 10)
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

            FloorIncluded -> {
                val floored = when (random.nextDouble()) {
                    in 0.0..0.5 -> random.nextNumber(0.1, 20.0).times(10).floor().times(0.1)
                    in 0.5..0.9 -> Add(
                        random.nextNumber(0.1, 10.0).times(10).floor().times(0.1),
                        random.nextNumber(0.1, 10.0).times(10).floor().times(0.1),
                    )
                    in 0.9..1.0 -> Multiply(
                        random.nextNumber(0.1, 10.0).times(10).floor().times(0.1),
                        random.nextNumber(0.1, 10.0).times(10).floor().times(0.1),
                    )
                    else -> throw NotImplementedError("Internal random values outside of [0, 1) are not handled")
                }

                val numbers: MutableList<Number> = mutableListOf(Floor(floored))
                for (_ in 1..random.nextInt(2, 4))
                    numbers.add(random.nextNumber(0.1, 10.0).times(10).floor().times(0.1))
                if (random.nextBoolean()) numbers.add(simpleFraction())

                when (random.nextBoolean()) {
                    true -> Add(numbers = numbers.shuffled(random).toTypedArray())
                    false -> Multiply(numbers = numbers.shuffled(random).toTypedArray())
                }
            }

            PowIncluded -> {
                val [base, exponent] = when (random.nextDouble()) {
                    in 0.0..0.25 -> Pair<Number, Number>(
                        random.nextInteger(2, 21),
                        listOf(
                            2.toNumber(),
                            2.toNumber(),
                            2.toNumber(),
                            3.toNumber(),
                            3.toNumber(),
                            4.toNumber(),
                        ).random(random)
                    )
                    in 0.25..0.5 -> Pair<Number, Number>(
                        AddAndMultiply.getEquation(random),
                        listOf(
                            2.toNumber(),
                            2.toNumber(),
                            2.toNumber(),
                            3.toNumber(),
                        ).random(random)
                    )
                    in 0.5..0.9 -> {
                        val root = random.nextInteger(2, 21)
                        Pair((root * root), 2.toNumber().inverse())
                    }
                    in 0.9..1.0 -> {
                        val root = random.nextInteger(2, 17)
                        Pair((root * root * root), 3.toNumber().inverse())
                    }
                    else -> throw NotImplementedError("Internal random values outside of [0, 1) are not handled")
                }

                val numbers: MutableList<Number> = mutableListOf(Pow(base, exponent))
                for (_ in 1..random.nextInt(2, 4))
                    numbers.add(random.nextNumber(0.1, 10.0).times(10).floor().times(0.1))
                if (random.nextBoolean()) numbers.add(simpleFraction())

                when (random.nextBoolean()) {
                    true -> Add(numbers = numbers.shuffled(random).toTypedArray())
                    false -> Multiply(numbers = numbers.shuffled(random).toTypedArray())
                }
            }

            All -> if (random.nextBoolean()) {
                Add(entries.random(random).getEquation(random), entries.random(random).getEquation(random))
            } else {
                Multiply(entries.random(random).getEquation(random), entries.random(random).getEquation(random))
            }
        }
    }
}