package com.example.firstapp.data

class Integer(internal val value: Int): Number() {
    override fun toDouble(): Double = value.toDouble()

    override fun plus(other: Number): Number {
        return when (other) {
            is Integer -> Integer(value + other.value)
            is Fraction -> Fraction(other.numerator + this * other.denominator, other.denominator)
            is Add -> other.plus(this)
            else -> Add(this, other)
        }
    }

    override fun negate() = Integer(-value)

    override fun times(other: Number): Number {
        return when (other) {
            is Integer -> Integer(value * other.value)
            is Fraction -> Fraction(this * other.numerator, other.denominator)
            is Add -> other.times(this)
            else -> Multiply(this, other)
        }
    }

    override fun inverse() = Fraction(1.toNumber(), this)
}

fun Int.toNumber(): Number {
    return Integer(this)
}