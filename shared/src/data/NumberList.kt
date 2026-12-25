package com.example.firstapp.data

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