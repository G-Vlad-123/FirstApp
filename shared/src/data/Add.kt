package com.example.firstapp.data

internal class Add(vararg numbers: Number) : Number() {
    internal val numbers = numbers.toList()

    override fun toDoubleOrNull(variables: Map<String, Double>?): Double? {
        var sum = 0.0

        for (number in numbers) {
            sum += number.toDoubleOrNull(variables) ?: return null
        }

        return sum
    }

    override fun toDouble(variables: Map<String, Double>?): Double {
        var sum = 0.0

        numbers.forEach {
            sum += it.toDouble(variables)
        }

        return sum
    }

    override fun toString(): String = numbers.joinToString(separator = " + ")

    override fun plus(other: Number) =
        Add(numbers = numbers.plus(other).map { it }.toTypedArray())

    override fun negate() =
        Add(numbers = numbers.map { -it }.toTypedArray())

    override fun times(other: Number) =
        Add(numbers = numbers.plus(other).map { it * other }.toTypedArray())

    override fun inverse() =
        Fraction(1.toNumber(), this)

    override fun pow(exponent: Number): Number =
        Pow(this, exponent)

    override fun floor(): Number = Floor(this)
}