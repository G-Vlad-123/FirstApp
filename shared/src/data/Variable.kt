package com.example.firstapp.data

class Variable(val variable: String): Number() {
    class VariableNotAssignedValue(val variable: String, override val message: String? = "Variable $variable not assigned") : NumberFormatException(message)

    override fun toDoubleOrNull(variables: Map<String, Double>?) =
        defaultMap.plus(map = variables ?: mapOf())[variable]

    override fun toDouble(variables: Map<String, Double>?) =
        this.toDoubleOrNull() ?: throw VariableNotAssignedValue(variable)

    override fun plus(other: Number): Number = Add(other, this)

    override fun negate(): Number = Negate(this)

    override fun times(other: Number): Number = Multiply(other, this)

    override fun inverse(): Number = Fraction(1.toNumber(), this)

    override fun pow(exponent: Number): Number = Pow(this, exponent)

    companion object {
        val PI = Variable("pi")
        val TAU = Variable("tau")
        val E = Variable("e")

        val defaultMap = mapOf(
            "pi" to kotlin.math.PI,
            "tau" to kotlin.math.TAU,
            "e" to kotlin.math.E,
        )
    }
}