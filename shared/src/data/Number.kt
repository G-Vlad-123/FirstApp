package com.example.firstapp.data

// I assume that both addition and multiplication are commutative
abstract class Number : Comparable<Number> {
    abstract fun toDoubleOrNull(variables: Map<String, Double>? = null): Double?

    open fun toDouble(variables: Map<String, Double>? = null) = this.toDoubleOrNull(variables) ?: throw NumberFormatException("Cannot convert $this to double")

    abstract operator fun plus(other: Number): Number
    abstract fun negate(): Number

    open operator fun minus(other: Number) = this.plus(other.negate())
    open operator fun unaryMinus() = this.negate()

    abstract operator fun times(other: Number): Number
    abstract fun inverse(): Number

    open operator fun div(other: Number) = this.times(other.inverse())

    abstract fun pow(exponent: Number): Number

    open fun sqrt() = pow(2.toNumber().inverse())
    open fun cbrt() = pow(3.toNumber().inverse())

    fun inc() = this + 1.toNumber()
    fun dec() = this - 1.toNumber()

    override fun compareTo(other: Number) =
        this.toDouble().compareTo(other.toDouble())

    override fun equals(other: Any?): Boolean {
        return when (other) {
            is Number -> (this.toDoubleOrNull() ?: (return false)) == (other.toDoubleOrNull() ?: (return false))
            is Int -> (this.toDoubleOrNull() ?: (return false)) == other.toDouble()
            is Double -> (this.toDoubleOrNull() ?: (return false)) == other
            else -> false
        }
    }

    open fun isAproximate(other: Number) = (this - other).absolute() < 1e-7.toNumber()

    override fun hashCode() = this::class.hashCode()

    open fun isZero() = this == ZERO

    open fun isNegative() = this < ZERO
    open fun isPositive() = this > ZERO

    open fun absolute() = if (this.isPositive()) this else -this

    companion object {
        val ZERO: Number = 0.toNumber()
        val ONE: Number = 0.toNumber()
    }
}

