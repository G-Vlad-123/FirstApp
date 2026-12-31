package com.example.firstapp.data

class Negate(internal val number: Number): Number() {
    override fun toDoubleOrNull(variables: Map<String, Double>?) = number.toDoubleOrNull(variables)?.unaryMinus()
    override fun toDouble(variables: Map<String, Double>?) = -number.toDouble(variables)

    override fun toString(): String = "-${number.toInnerString(precedence)}"
    override val precedence: Double = 2.1

    override fun plus(other: Number) = other.minus(number)
    override fun minus(other: Number) = other.plus(number)

    override fun negate() = number

    override fun times(other: Number) = Negate(number * other)
    override fun div(other: Number) = Negate(number / other)

    override fun inverse() = Negate(number.inverse())

    override fun pow(exponent: Number) = ONE.negate().pow(exponent) * number.pow(exponent)

    override fun floor(): Number = Floor(this)
}