package com.example.firstapp.data

// I assume that both addition and multiplication are commutative
abstract class Number : Input, Comparable<Number> {
    abstract fun toDouble(): Double

    override fun evaluate() = arrayOf(this).iterator()

    abstract operator fun plus(other: Number): Number
    abstract fun negate(): Number

    open operator fun minus(other: Number) = this.plus(other.negate())
    open operator fun unaryMinus() = this.negate()

    abstract operator fun times(other: Number): Number
    abstract fun inverse(): Number

    open operator fun div(other: Number) = this.times(other.inverse())

    fun inc() = this + 1.toNumber()
    fun dec() = this - 1.toNumber()

    override fun compareTo(other: Number) =
        this.toDouble().compareTo(other.toDouble())

    fun isZero() = this.compareTo(0.toNumber()) == 0

    fun isNonZero() = this.compareTo(0.toNumber()) != 0

    fun isNegative() = this <= 0.toNumber()
    fun isPositive() = this >= 0.toNumber()

    fun absolute() = if (this.isPositive()) this else -this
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

