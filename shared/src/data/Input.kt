package com.example.firstapp.data

interface Input {
    fun evaluate(): Iterator<Number>

    fun sum(): Number {
        var sum = 0.toNumber()
        this.evaluate().forEach { sum += it }
        return sum
    }

    fun product(): Number {
        var product = 1.toNumber()
        this.evaluate().forEach { product *= it }
        return product
    }
}