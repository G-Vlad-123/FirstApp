package com.example.firstapp.data

internal class Add(vararg numbers: Number) : Number() {
    internal val numbers = NumberList(*numbers)

    override fun toDouble(): Double {
        var sum = 0.0

        numbers.forEach {
            sum += it.toDouble()
        }

        return sum
    }

    override fun plus(other: Number) =
        Add(numbers = numbers.plus(other).map { it }.toTypedArray())

    override fun negate() =
        Add(numbers = numbers.map { -it }.toTypedArray())

    override fun times(other: Number) =
        Add(numbers = numbers.plus(other).map { it * other }.toTypedArray())

    override fun inverse() =
        Fraction(1.toNumber(), this)
}