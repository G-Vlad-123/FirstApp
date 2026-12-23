package com.example.firstapp

import kotlin.math.sign

open class Number(internal var numerator: Int, internal var denominator: UInt = 1u) : Input, Comparable<Number> {
    init {
        if (denominator == 0u) {
            throw IllegalArgumentException("Denominator must be non-zero")
        }

        if (numerator != 0) {
            val gcd = gcd(numerator, denominator)
            numerator /= gcd.toInt()
            denominator /= gcd
        } else {
            denominator = 1u
        }
    }

    override fun compareTo(other: Number): Int {
        return (numerator * other.denominator.toLong()).compareTo(other.numerator * denominator.toLong())
    }

    final override fun evaluate(): Iterator<Number> {
        return arrayOf(this).iterator()
    }

    final override fun sum(): Number = this
    final override fun product(): Number = this

    open fun toDouble(): Double {
        return numerator.toDouble() / denominator.toDouble()
    }

    open operator fun plus(rhs: Number): Number {
        return when {
            this.denominator == rhs.denominator -> Number(this.numerator + rhs.numerator, this.denominator)
            else -> Number(
                this.numerator * rhs.denominator.toInt() + rhs.numerator * this.denominator.toInt(),
                this.denominator * rhs.denominator,
            )
        }
    }

    open operator fun minus(rhs: Number): Number {
        return this.plus(rhs.unaryMinus())
    }

    open operator fun minusAssign(rhs: Number) {
        when {
            this.denominator == rhs.denominator -> this.numerator -= rhs.numerator
            else -> {
                this.numerator = this.numerator * rhs.denominator.toInt() - rhs.numerator * this.denominator.toInt()
                this.denominator *= rhs.denominator
            }
        }
    }

    open operator fun unaryMinus(): Number {
        return Number(-numerator, denominator)
    }

    open operator fun inc(): Number {
        return Number(numerator + denominator.toInt(), denominator)
    }

    open operator fun dec(): Number {
        return Number(numerator - denominator.toInt(), denominator)
    }

    open operator fun times(rhs: Number): Number {
        return Number(this.numerator * rhs.numerator, this.denominator * rhs.denominator)
    }

    open operator fun div(rhs: Number): Number {
        // TODO: the modifier code WILL cause a bug, make a special modifier class later
        return Number(this.numerator * rhs.denominator.toInt() * rhs.numerator.sign, this.denominator * rhs.numerator.toUInt())
    }

    companion object {
        val ZERO: Number = Number(0)
        val ONE: Number = Number(1)
    }
}

class NumberList(vararg numbers: Number) : Input, List<Number> {
    private val numbers = numbers.toList()

    override fun evaluate(): Iterator<Number> = numbers.iterator()
    override fun iterator(): Iterator<Number> = numbers.iterator()
    override fun toString() = numbers.joinToString(", ")
    override fun contains(element: Number): Boolean = numbers.contains(element)
    override fun containsAll(elements: Collection<Number>): Boolean = numbers.containsAll(elements)
    override fun get(index: Int): Number = numbers[index]
    override fun indexOf(element: Number): Int = numbers.indexOf(element)
    override fun isEmpty(): Boolean = numbers.isEmpty()
    override fun lastIndexOf(element: Number): Int = numbers.lastIndexOf(element)
    override fun listIterator(): ListIterator<Number> = numbers.listIterator()
    override fun listIterator(index: Int): ListIterator<Number> = numbers.listIterator(index)
    override fun subList(fromIndex: Int, toIndex: Int): List<Number> = numbers.subList(fromIndex, toIndex)
    override val size: Int
        get() = numbers.size
}

private fun gcd(a: Int, b: UInt): UInt {
    return 1u
}
