package com.example.firstapp.data

import kotlin.math.pow

class Integer(internal val value: Int): Number() {
    override fun toDoubleOrNull(variables: Map<String, Double>?): Double = value.toDouble()
    override fun toDouble(variables: Map<String, Double>?): Double = value.toDouble()

    override fun toString() = value.toString()
    override val precedence = Double.POSITIVE_INFINITY

    override fun plus(other: Number): Number {
        return when (other) {
            is Integer -> Integer(value + other.value)
            is Real -> Real(value + other.value)
            is Fraction -> Fraction(other.numerator + this * other.denominator, other.denominator)
            is Add -> other.plus(this)
            is Negate if other.number.negate() !is Negate -> this - other.number
            else -> Add(this, other)
        }
    }

    override fun negate() = Integer(-value)

    override fun times(other: Number): Number {
        return when (other) {
            is Integer -> Integer(value * other.value)
            is Real -> Real(value * other.value)
            is Fraction -> Fraction(this * other.numerator, other.denominator)
            is Add -> other.times(this)
            is Multiply -> other.times(this)
            is Negate -> -(this * other.number)
            else -> Multiply(this, other)
        }
    }

    override fun inverse() = Fraction(ONE, this)

    override fun pow(exponent: Number): Number {
        return when (exponent) {
            is Integer -> pow(exponent.value)
            is Real -> Real(value.toDouble().pow(exponent.value))
            is Negate -> this.pow(exponent.number).inverse()
            else -> Pow(this, exponent)
        }
    }

    internal fun pow(exponent: Int): Number {
        if (exponent < 0) return pow(-exponent).inverse()
        if (exponent == 0) return ONE
        if (exponent == 1) return this

        val pow = pow(exponent / 2)

        return if (exponent % 2 == 0) pow * pow else pow * pow * this
    }

    override fun sqrt() = Real(kotlin.math.sqrt(value.toDouble()))
    override fun cbrt() = Real(kotlin.math.cbrt(value.toDouble()))

    override fun floor(): Number = this
    override fun ceil(): Number = this
    override fun round(): Number = this
    override fun decimalPart(): Number = ZERO
}
