package com.example.firstapp.data

class Fraction(internal var numerator: Number, internal var denominator: Number): Number() {
    init {
        if (denominator.isZero()) {
            throw IllegalArgumentException("Denominator must be non-zero")
        }

        if (denominator.isNegative()) {
            numerator = numerator.negate()
            denominator = denominator.negate()
        }

        if (numerator.isZero())  {
            denominator = ONE
        }
    }

    override fun toDoubleOrNull(variables: Map<String, Double>?): Double? {
        return (numerator.toDoubleOrNull(variables) ?: return null) / (denominator.toDoubleOrNull(variables) ?: return null)
    }

    override fun toDouble(variables: Map<String, Double>?): Double {
        return numerator.toDouble(variables) / denominator.toDouble(variables)
    }

    override fun toString() =
        "${numerator.toInnerString(precedence)} / ${denominator.toInnerString(precedence)}"
    override val precedence: Double = 2.1

    override fun plus(other: Number): Fraction {
        return when (other) {
            is Fraction -> when {
                this.denominator == other.denominator -> Fraction(this.numerator + other.numerator, this.denominator)
                else -> Fraction(
                    this.numerator * other.denominator + other.numerator * this.denominator,
                    this.denominator * other.denominator,
                )
            }
            else -> Fraction(numerator + other * denominator, denominator)
        }
    }

    override fun negate() = Fraction(-numerator, denominator)

    override fun times(other: Number): Fraction {
        return when (other) {
            is Fraction -> Fraction(this.numerator * other.numerator, this.denominator * other.denominator)
            else -> Fraction(numerator * other, denominator)
        }
    }

    override fun inverse() = if (numerator != ONE) Fraction(denominator, numerator) else denominator

    override fun div(other: Number): Fraction {
        return when (other) {
            is Fraction -> Fraction(this.numerator * other.denominator, this.denominator * other.numerator)
            else -> Fraction(numerator, denominator * other)
        }
    }

    override fun pow(exponent: Number) =
        if (exponent.isPositive()) Fraction(numerator.pow(exponent), denominator.pow(exponent))
        else Fraction(denominator.pow(exponent), numerator.pow(exponent))

    override fun floor(): Number = Floor(this)
}
