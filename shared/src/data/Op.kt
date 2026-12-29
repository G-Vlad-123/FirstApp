package com.example.firstapp.data

enum class Op(val display: Char) {
    ADD('+'),
    SUBTRACT('-'),
    MULTIPLY('*'),
    DIVIDE('/'),
    EXPONENTIATE('^');

    fun compute(lhs: Number, rhs: Number) = when (this) {
        ADD -> lhs + rhs
        SUBTRACT -> lhs - rhs
        MULTIPLY -> lhs * rhs
        DIVIDE -> lhs / rhs
        EXPONENTIATE -> lhs.pow(rhs)
    }
}
