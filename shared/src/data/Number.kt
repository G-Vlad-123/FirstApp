package com.example.firstapp.data

// I assume that both addition and multiplication are commutative
abstract class Number : Input, Comparable<Number> {
    abstract fun toDouble(): Double

    override fun evaluate() = arrayOf(this).iterator()

    abstract operator fun plus(other: Number): Number
    abstract fun negate(): Number

    open operator fun minus(other: Number) = this.plus(other.negate())
    open operator fun unaryMinus() = this.negate()

    abstract operator fun times(other: Number): Number
    abstract fun inverse(): Number

    open operator fun div(other: Number) = this.times(other.inverse())

    fun inc() = this + 1.toNumber()
    fun dec() = this - 1.toNumber()

    override fun compareTo(other: Number) =
        this.toDouble().compareTo(other.toDouble())

    override fun equals(other: Any?) = when (other) {
        is Number -> this.toDouble().equals(other.toDouble())
        else -> false
    }

    override fun hashCode() = this::class.hashCode()

    fun isZero() = this.compareTo(0.toNumber()) == 0

    fun isNonZero() = this.compareTo(0.toNumber()) != 0

    fun isNegative() = this <= 0.toNumber()
    fun isPositive() = this >= 0.toNumber()

    fun absolute() = if (this.isPositive()) this else -this
}

