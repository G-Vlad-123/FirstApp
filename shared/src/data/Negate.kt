package com.example.firstapp.data

internal class Negate(val number: Number): Number() {
    override fun toDoubleOrNull(variables: Map<String, Double>?) = number.toDoubleOrNull(variables)?.unaryMinus()
    override fun toDouble(variables: Map<String, Double>?) = -number.toDouble(variables)

    override fun plus(other: Number) = other.minus(number)
    override fun minus(other: Number) = other.plus(number)

    override fun negate() = number

    override fun times(other: Number) = Negate(number * other)
    override fun div(other: Number) = Negate(number / other)

    override fun inverse() = Negate(number.inverse())

    override fun pow(exponent: Number) = (-1).toNumber().pow(exponent) * number.pow(exponent)
}