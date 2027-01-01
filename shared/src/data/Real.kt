package com.example.firstapp.data

import kotlin.math.pow

// Should be guaranteed to not be neither NaN nor an infinity
class Real(internal val value: Double): Number() {
    init {
        if (value.isNaN()) throw NumberFormatException("Cannot convert NaN to a valid Number")
        if (value.isInfinite()) throw NumberFormatException("Cannot convert infinity to a valid Number")
    }

    override fun toDoubleOrNull(variables: Map<String, Double>?) = value
    override fun toDouble(variables: Map<String, Double>?) = value

    override fun toString() =
        if (value != kotlin.math.floor(value))
            kotlin.math.floor(value.times(100))
                .div(100)
                .toString()
        else value.toInt().toString()
    override val precedence = Double.POSITIVE_INFINITY

    override fun plus(other: Number): Number {
        return when (other) {
            is Real -> Real(value + other.value)
            is Integer -> Real(value + other.value)
            is Fraction -> Fraction(other.numerator + this * other.denominator, other.denominator)
            is Add -> other.plus(this)
            is Negate if other.number.negate() !is Negate -> this - other.number
            else -> Add(this, other)
        }
    }

    override fun negate() = Real(-value)

    override fun times(other: Number): Number {
        return when (other) {
            is Real -> Real(value * other.value)
            is Integer -> Real(value * other.value)
            is Fraction -> Fraction(this * other.numerator, other.denominator)
            is Add -> other.times(this)
            is Multiply -> other.times(this)
            is Negate -> -(this * other.number)
            else -> Multiply(this, other)
        }
    }

    // Not sure if I want to return Real(1/value) or Fraction(1, value)
    override fun inverse(): Number = Fraction(ONE, this)

    override fun pow(exponent: Number): Number {
        return when (exponent) {
            is Integer -> Real(value.pow(exponent.value))
            is Real -> Real(value.pow(exponent.value))
            is Negate -> this.pow(exponent.number).inverse()
            else -> Pow(this, exponent)
        }
    }

    override fun sqrt() = Real(kotlin.math.sqrt(value))
    override fun cbrt() = Real(kotlin.math.cbrt(value))

    override fun floor(): Number = Integer(kotlin.math.floor(value).toInt())
    override fun ceil(): Number = Integer(kotlin.math.ceil(value).toInt())
    override fun round(): Number = Integer(kotlin.math.round(value).toInt())
}