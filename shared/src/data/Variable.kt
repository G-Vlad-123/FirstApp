package com.example.firstapp.data

class Variable(internal val variable: String): Number() {
    class VariableNotAssignedValue(val variable: String, override val message: String? = "Variable $variable not assigned") : NumberFormatException(message)

    val name: String
        get() = variable

    override fun toDoubleOrNull(variables: Map<String, Double>?): Double? =
        defaultContext.mapValues( { [_, value] -> value.toDoubleOrNull(variables) } ).plus(map = variables ?: mapOf())[variable]

    override fun toString() = variable
    override val precedence = Double.POSITIVE_INFINITY

    override fun toDouble(variables: Map<String, Double>?) =
        this.toDoubleOrNull() ?: throw VariableNotAssignedValue(variable)

    override fun plus(other: Number): Number = Add(other, this)

    override fun negate(): Number = Negate(this)

    override fun times(other: Number): Number = Multiply(other, this)

    override fun inverse(): Number = Fraction(ONE, this)

    override fun pow(exponent: Number): Number = Pow(this, exponent)

    override fun floor(): Number = Floor(this)

    companion object {
        val PI = Variable("pi")
        val TAU = Variable("tau")
        val E = Variable("e")
    }
}