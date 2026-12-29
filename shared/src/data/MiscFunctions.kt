package com.example.firstapp.data

import kotlin.random.Random

fun Random.nextNumber(): Number = nextDouble().toNumber()
fun Random.nextNumber(until: Double): Number = nextDouble(until).toNumber()
fun Random.nextNumber(until: Number): Number = nextDouble(until.toDouble()).toNumber()
fun Random.nextNumber(from: Double, until: Double): Number = nextDouble(from, until).toNumber()
fun Random.nextNumber(from: Number, until: Number): Number = nextDouble(from.toDouble(), until.toDouble()).toNumber()

internal fun Number.toInnerString(): String {
    return when {
        this.inlineInInnerString -> this.toString()
        else -> "($this)"
    }
}
