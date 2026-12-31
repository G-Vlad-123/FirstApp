package com.example.firstapp.data

class Multiply(vararg numbers: Number): Number() {
    internal val numbers = numbers.toList()

    override fun toDoubleOrNull(variables: Map<String, Double>?) =
        numbers.fold<Number, Double?>(1.0) { acc, number ->
            when (acc) {
                null -> null
                else -> number.toDoubleOrNull(variables)?.times(acc)
            }
        }

    override fun toString() = numbers.joinToString(separator = " * ", transform = { it.toInnerString(precedence) })
    override val precedence: Double = 2.0

    override fun plus(other: Number) = Add(this, other)

    override fun negate() = Negate(this)

    override fun times(other: Number) =
        Multiply(numbers = numbers.plus(other).map { it }.toTypedArray())

    override fun inverse() =
        Multiply(numbers = numbers.map { it.inverse() }.toTypedArray())

    override fun pow(exponent: Number): Number =
        Pow(this, exponent)

    override fun floor() = Floor(this)
}