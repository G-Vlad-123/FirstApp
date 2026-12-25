package com.example.firstapp.data

enum class Op(val display: Char) {
    ADD('+'),
    SUBTRACT('-'),
    MULTIPLY('*'),
    ;

    fun <I: Input>compute(inputs: I): Number? {
        return when (this) {
            ADD -> inputs.sum()
            SUBTRACT -> {
                // not my best work :'(
                var num = 1.toNumber()
                var sign = 1.toNumber()
                inputs.evaluate().forEach {
                    num += it * sign
                    sign = sign.negate()
                }
                num
            }
            MULTIPLY -> inputs.product()
        }
    }
}
