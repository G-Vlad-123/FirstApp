package com.example.firstapp.data

private fun Double.floor() = kotlin.math.floor(this)

class Floor(internal val number: Number): Number() {
    override fun toDoubleOrNull(variables: Map<String, Double>?) =
        number.toDoubleOrNull(variables)?.floor()

    override fun toString() = "floor($number)"
    override val precedence = Double.POSITIVE_INFINITY

    override fun plus(other: Number): Number = Add(this, other)

    override fun negate(): Number = Negate(this)

    override fun times(other: Number): Number = Multiply(this, other)

    override fun inverse(): Number = Fraction(ONE, this)

    override fun floor(): Number = this

    override fun pow(exponent: Number): Number = Pow(exponent, this)
}