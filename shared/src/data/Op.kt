package com.example.firstapp.data

enum class Op(val display: Char) {
    ADD('+');

    fun <I: Input>compute(inputs: I): Fraction? {
        return when (this) {
            ADD -> inputs.sum()
        }
    }
}
