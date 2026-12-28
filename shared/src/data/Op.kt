package com.example.firstapp.data

enum class Op(val display: Char) {
    ADD('+'),
    SUBTRACT('-'),
    MULTIPLY('*'),
    DIVIDE('/'),
    EXPONENTIATE('^'),
    FACTORIALIZE('!'),
    PERCENT('%'),
}

fun Char.toOpOrNull() =
    when (this) {
        '+' -> Op.ADD
        '-' -> Op.SUBTRACT
        '*' -> Op.MULTIPLY
        '/' -> Op.DIVIDE
        '^' -> Op.EXPONENTIATE
        '!' -> Op.FACTORIALIZE
        '%' -> Op.PERCENT
        else -> null
    }

fun Char.toOp() = this.toOpOrNull() ?: throw IllegalStateException("Unknown op: $this")
fun Char.isOp() = this.toOpOrNull() != null
