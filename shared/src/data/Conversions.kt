package com.example.firstapp.data

fun Int.toNumber(): Number {
    return Integer(this)
}

fun List<Number>.toNumberList() = NumberList(numbers = this.map { it }.toTypedArray())

fun String.toNumber(): Number {
    TODO("Arbitrary number parsing not yet implemented")
}
