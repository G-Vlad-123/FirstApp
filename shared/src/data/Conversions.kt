package com.example.firstapp.data

fun Int.toNumber(): Integer {
    return Integer(this)
}

fun Double.toNumber(): Real {
    if (isNaN()) throw NumberFormatException("Cannot convert NaN to a valid Number")
    if (isInfinite()) throw NumberFormatException("Cannot convert infinity to a valid Number")
    return Real(this)
}

fun Double.toNumberOrNull(): Real? {
    if (isNaN()) return null
    if (isInfinite()) return null
    return Real(this)
}

fun Char.toOpOrNull() =
    when (this) {
        '+' -> Op.ADD
        '-' -> Op.SUBTRACT
        '*' -> Op.MULTIPLY
        '/' -> Op.DIVIDE
        '^' -> Op.EXPONENTIATE
        else -> null
    }

fun Char.toOp() = this.toOpOrNull() ?: throw IllegalStateException("Unknown op: $this")
fun Char.isOp() = this.toOpOrNull() != null

private sealed class Element
private data class NumberElement(val number: Number) : Element()
private data class OpElement(val op: Op) : Element()
private object EOF : Element()

private sealed class State {
    open fun process(char: Char, addElement: (Element) -> Unit): State {
        return when {
            char.isWhitespace() -> processWhitespace(addElement)
            char.isDigit() -> processDigit(char, addElement)
            char.isLetter() -> processLetter(char, addElement)
            char.isOp() -> processSymbol(char, addElement)
            char == '.' -> processDot(addElement)
            char == '(' -> processParenthesis(true, addElement)
            char == ')' -> processParenthesis(false, addElement)
            else -> throw NumberFormatException("Unexpected character: '$char'")
        }
    }

    protected open fun processWhitespace(addElement: (Element) -> Unit): State {
        finish(addElement)
        return ReadingNothing
    }

    protected open fun processDigit(digit: Char, addElement: (Element) -> Unit): State {
        finish(addElement)
        return ReadingInteger(ReadingInteger.Sign.POSITIVE, digit.digitToInt())
    }

    protected open fun processLetter(letter: Char, addElement: (Element) -> Unit): State {
        finish(addElement)
        return ReadingVariable(letter.toString())
    }

    protected open fun processSymbol(symbol: Char, addElement: (Element) -> Unit): State {
        finish(addElement)
        return ReadingSymbol(symbol)
    }

    protected open fun processDot(addElement: (Element) -> Unit): State {
        finish(addElement)
        return ReadingReal(0.0)
    }

    protected open fun processParenthesis(open: Boolean, addElement: (Element) -> Unit): State = if (open) {
        finish(addElement)
        return ReadingParenthesis()
    } else throw ArithmeticException("Missing `(` for `)`")


    abstract fun finish(addElement: (Element) -> Unit)
}

private object ReadingNothing : State() {
    override fun processWhitespace(addElement: (Element) -> Unit) = this
    override fun finish(addElement: (Element) -> Unit) { /* no-op */ }
}

private class ReadingParenthesis: State() {
    var contents: String = ""
    var depth = 0

    override fun process(char: Char, addElement: (Element) -> Unit): State {
        when (char) {
            '(' -> depth += 1
            ')' -> {
                depth -= 1
                if (depth < 0) {
                    val number = contents.toNumber()
                    addElement(NumberElement(number))
                    return ReadingNothing
                }
            }
            else -> contents += char
        }

        return this
    }

    override fun processWhitespace(addElement: (Element) -> Unit) = throw NotImplementedError()
    override fun processDigit(digit: Char, addElement: (Element) -> Unit) = throw NotImplementedError()
    override fun processLetter(letter: Char, addElement: (Element) -> Unit) = throw NotImplementedError()
    override fun processSymbol(symbol: Char, addElement: (Element) -> Unit) = throw NotImplementedError()
    override fun processDot(addElement: (Element) -> Unit) = throw NotImplementedError()
    override fun processParenthesis(open: Boolean, addElement: (Element) -> Unit) = throw NotImplementedError()

    override fun finish(addElement: (Element) -> Unit) {
        throw NumberFormatException("Missing `)` for `(`")
    }
}

private class ReadingInteger(val sign: Sign, var value: Int = 0): State() {
    enum class Sign(val int: Int) {
        POSITIVE(int = 1), NEGATIVE(int = -1)
    }

    override fun processDigit(digit: Char, addElement: (Element) -> Unit): State {
        value = value * 10 + digit.digitToInt()
        return this
    }
    override fun processDot(addElement: (Element) -> Unit): State {
        return ReadingReal((value * sign.int).toDouble())
    }

    override fun finish(addElement: (Element) -> Unit) {
        addElement(NumberElement((value * sign.int).toNumber()))
    }
}

private class ReadingReal(var value: Double = 0.0): State() {
    var order = 0.1

    override fun processDigit(digit: Char, addElement: (Element) -> Unit): State {
        value += digit.digitToInt() * order
        order *= 0.1
        return this
    }
    override fun processDot(addElement: (Element) -> Unit): State {
        throw ArithmeticException("Found multiple dots inside a single number")
    }

    override fun finish(addElement: (Element) -> Unit) {
        addElement(NumberElement(value.toNumber()))
    }
}

private class ReadingSymbol(val symbol: Char): State() {
    override fun processDot(addElement: (Element) -> Unit) = if (symbol == '-') ReadingReal(-0.0)
        else super.processDot(addElement)

    override fun processDigit(digit: Char, addElement: (Element) -> Unit) = if (symbol == '-') ReadingInteger(ReadingInteger.Sign.NEGATIVE)
        else super.processDigit(digit, addElement)

    override fun finish(addElement: (Element) -> Unit) {
        addElement(OpElement(symbol.toOp()))
    }
}

private class ReadingVariable(var name: String = ""): State() {
    override fun processDigit(digit: Char, addElement: (Element) -> Unit): State {
        name += digit
        return this
    }
    override fun processLetter(letter: Char, addElement: (Element) -> Unit): State {
        name += letter
        return this
    }

    override fun finish(addElement: (Element) -> Unit) {
        addElement(NumberElement(Variable(name)))
    }
}

private fun List<Element>.mergeElements(): Number {
    fun Op.precedenceLeft() = when (this) {
        Op.ADD -> 10
        Op.SUBTRACT -> 10
        Op.MULTIPLY -> 20
        Op.DIVIDE -> 20
        Op.EXPONENTIATE -> 31
    }

    fun Op.precedenceRight() = when (this) {
        Op.ADD -> 11
        Op.SUBTRACT -> 11
        Op.MULTIPLY -> 21
        Op.DIVIDE -> 21
        Op.EXPONENTIATE -> 30
    }

    var current = 0

    fun next(): Element {
        val next = this.getOrElse(current) { EOF }
        current++
        return next
    }

    fun peek() = this.getOrElse(current + 1) { EOF }

    fun parseElement(rhsPrecedence: Int): Number {
        var leftNumber = when (val it = next()) {
            is NumberElement -> it.number
            is OpElement -> if (it.op == Op.SUBTRACT) {
                when (val it2 = next()) {
                    is NumberElement -> it2.number
                    else -> throw NumberFormatException("Unexpected ${it.op}")
                }
            } else throw NumberFormatException("Unexpected ${it.op}")
            is EOF -> throw NumberFormatException("Unexpected empty expression")
        }

        while (true) {
            val op = when (val it = peek()) {
                is EOF -> return leftNumber
                is OpElement -> it.op
                is NumberElement -> throw NumberFormatException("Unexpected number ${it.number.toDouble()}") // FIXME: There is a bug here and I am not sure what yet
            }
            val lhsPrecedence = op.precedenceLeft()
            if (lhsPrecedence < rhsPrecedence) break
            val _ = next()
            val rightNumber = parseElement(op.precedenceRight())
            leftNumber = op.compute(leftNumber, rightNumber)
        }

        return leftNumber
    }

    return parseElement(Int.MIN_VALUE)
}

fun String.toNumber(): Number {

    val elements: MutableList<Element> = mutableListOf()
    var state: State = ReadingNothing

    try {
        this.forEach {
            char -> state = state.process(
                char = char,
                addElement = { elem -> elements.add(elem) },
            )
        }
    }
    finally {
        state.finish(addElement = { elem -> elements.add(elem) })
    }

    return elements.mergeElements()
}
