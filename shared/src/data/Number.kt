package com.example.firstapp.data

// I assume that both addition and multiplication are commutative
abstract class Number : Comparable<Number> {
//    internal var contextVariables = defaultContext
//
//    open fun addVariable(variable: String, value: Number): Number {
//        contextVariables += variable to value
//        return this
//    }
//
//    open fun addVariable(variable: String, value: Int) = addVariable(variable, value.toNumber())
//    open fun addVariable(variable: String, value: Double) = addVariable(variable, value.toNumber())
//
//    open fun addVariable(variables: Map<String, Number>): Number {
//        contextVariables += variables
//        return this
//    }
//
//    open fun addVariable(variables: Map<String, Int>) = addVariable(variables.mapValues { [_, value] -> value.toNumber() })
//    open fun addVariable(variables: Map<String, Double>) = addVariable(variables.mapValues { [_, value] -> value.toNumber() })
//
//    open fun removeVariable(vararg variable: String): Number {
//        contextVariables -= variable
//        return this
//    }

    abstract fun toDoubleOrNull(variables: Map<String, Double>? = null): Double?

    open fun toDouble(variables: Map<String, Double>? = null) = this.toDoubleOrNull(variables) ?: throw NumberFormatException("Cannot convert $this to double")

    abstract override fun toString(): String
    internal open val inlineInInnerString = false

    abstract operator fun plus(other: Number): Number
    abstract fun negate(): Number

    open operator fun plus(other: Int) = this + other.toNumber()
    open operator fun plus(other: Double) = this + other.toNumber()
    open operator fun minus(other: Number) = this.plus(other.negate())
    open operator fun minus(other: Int) = this - other.toNumber()
    open operator fun minus(other: Double) = this - other.toNumber()
    open operator fun unaryMinus() = this.negate()

    abstract operator fun times(other: Number): Number
    abstract fun inverse(): Number

    open operator fun times(other: Int) = this * other.toNumber()
    open operator fun times(other: Double) = this * other.toNumber()

    open operator fun div(other: Number) = this.times(other.inverse())
    open operator fun div(other: Int) = this / other.toNumber()
    open operator fun div(other: Double) = this / other.toNumber()

    abstract fun pow(exponent: Number): Number

    open fun sqrt() = pow(2.toNumber().inverse())
    open fun cbrt() = pow(3.toNumber().inverse())

    abstract fun floor(): Number

    open fun ceil(): Number {
        val floor = floor()
        return if (this == floor) this else this.inc()
    }

    open fun round(): Number {
        val floor = floor()
        return if (this - floor < 2.toNumber().inverse()) this else this.inc()
    }

    open fun decimalPart(): Number = this - floor()

    fun inc() = this + ONE
    fun dec() = this - ONE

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

    open fun isApproximate(other: Number) = (this - other).absolute() < 1e-7.toNumber()

    override fun hashCode() = this::class.hashCode()

    open fun isZero() = this == ZERO

    open fun isNegative() = this < ZERO
    open fun isPositive() = this > ZERO

    open fun absolute() = if (this.isPositive()) this else -this

    companion object {
        val ZERO: Number = 0.toNumber()
        val ONE: Number = 0.toNumber()

        internal val defaultContext: Map<String, Number> = mapOf(
            "pi" to kotlin.math.PI.toNumber(),
            "tau" to kotlin.math.TAU.toNumber(),
            "e" to kotlin.math.E.toNumber(),
        )
    }
}

