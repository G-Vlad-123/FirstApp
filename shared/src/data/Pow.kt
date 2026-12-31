package com.example.firstapp.data

import kotlin.math.pow

class Pow(internal val base: Number, internal val exponent: Number): Number() {
    override fun toDoubleOrNull(variables: Map<String, Double>?): Double? {
        return base.toDoubleOrNull(variables)?.pow(exponent.toDoubleOrNull(variables) ?: return null)
    }

    override fun toDouble(variables: Map<String, Double>?) = base.toDouble(variables).pow(exponent.toDouble(variables))

    override fun toString(): String = "${base.toInnerString(precedence)} ^ ${exponent.toInnerString(precedence)}"
    override val precedence: Double = 3.0

    override fun plus(other: Number): Number = Add(this, other)

    override fun negate(): Number = Negate(this)

    override fun times(other: Number): Number {
        return when (other) {
            is Pow if (this.base == other.base) -> Pow(base, exponent + other.exponent)
            is Pow if (this.exponent == other.exponent) -> Pow(base * other.base, exponent)
            base -> Pow(base, exponent.inc())
            base.inverse() -> Pow(base, exponent.dec())
            else -> Multiply(this, other)
        }
    }

    override fun inverse() = Pow(base, -exponent)

    override fun pow(exponent: Number) = Pow(base, this.exponent * exponent)
    override fun sqrt() = Pow(base, exponent / 2.toNumber())
    override fun cbrt() = Pow(base, exponent / 3.toNumber())

    override fun floor(): Number = Floor(this)
}