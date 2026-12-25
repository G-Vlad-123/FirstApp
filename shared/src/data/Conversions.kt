package com.example.firstapp.data

fun Int.toNumber(): Number {
    return Integer(this)
}

fun String.toNumber(): Number {
    TODO("Arbitrary number parsing not yet implemented")
}
