package com.example.firstapp

interface Input {
    fun evaluate(): Iterator<Number>

    fun sum(): Number {
        var sum = Number.ZERO
        this.evaluate().forEach { sum += it }
        return sum
    }

    fun product(): Number {
        var product = Number.ONE
        this.evaluate().forEach { product *= it }
        return product
    }
}