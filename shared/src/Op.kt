package com.example.firstapp

enum class Op(val display: Char) {
    ADD('+');

    fun <I: Input>compute(inputs: I): Number? {
        return when (this) {
            Op.ADD -> inputs.sum()
        }
    }
}
