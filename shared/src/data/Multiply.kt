package com.example.firstapp.data

internal class Multiply(vararg numbers: Number): Number() {
    internal val numbers = NumberList(*numbers)

    override fun toDouble() =
        numbers.fold(1.0) { acc, number -> acc * number.toDouble() }

    override fun plus(other: Number) = Add(this, other)

    override fun negate() =
        Multiply(numbers = numbers.mapIndexed { index, number -> if (index != 0) number else -number }.toTypedArray())

    override fun times(other: Number) =
        Multiply(numbers = numbers.plus(other).map { it }.toTypedArray())

    override fun inverse() =
        Multiply(numbers = numbers.map { it.inverse() }.toTypedArray())
}