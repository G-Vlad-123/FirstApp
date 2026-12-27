package com.example.firstapp.data

fun Int.toNumber(): Number {
    return Integer(this)
}

fun List<Number>.toNumberList() = NumberList(numbers = this.map { it }.toTypedArray())

private sealed class Element
private data class NumberElement(val number: Number) : Element()
private data class OpElement(val op: Op) : Element()

private const val symbols = "+-*/^!%"

private sealed class State {
    open fun process(char: Char, addElement: (Element) -> Unit): State {
        return when {
            char.isWhitespace() -> processWhitespace(addElement)
            char.isDigit() -> processDigit(char, addElement)
            char.isLetter() -> processLetter(char, addElement)
            char in symbols -> processSymbol(char, addElement)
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

    override fun process(char: Char, addElement: (Element) -> Unit): State {
        var depth = 0u

        when (char) {
            '(' -> depth++
            ')' -> try { depth-- } catch (_: ArithmeticException) {
                val number = contents.toNumber()
                addElement(NumberElement(number))
                return ReadingNothing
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
        TODO("Numbers don't yet support arbitrary real values")
    }
}

private class ReadingSymbol(val symbol: Char): State() {
    override fun processDot(addElement: (Element) -> Unit) = if (symbol == '-') ReadingReal(-0.0)
        else super.processDot(addElement)

    override fun processDigit(digit: Char, addElement: (Element) -> Unit) = if (symbol == '-') ReadingInteger(ReadingInteger.Sign.NEGATIVE)
        else super.processDigit(digit, addElement)

    override fun finish(addElement: (Element) -> Unit) {
        val op = when (symbol) {
            '+' -> Op.ADD
            '-' -> Op.SUBTRACT
            '*' -> Op.MULTIPLY
            '/' -> throw NotImplementedError("(ReadingSymbol as State).finish Op.DIVIDE") // TODO
            '^' -> throw NotImplementedError("(ReadingSymbol as State).finish Op.EXPONENCIATE") // TODO
            '!' -> throw NotImplementedError("(ReadingSymbol as State).finish Op.FACTORIALIZE") // TODO
            '%' -> throw NotImplementedError("(ReadingSymbol as State).finish Op.PERCENT") // TODO
            else -> throw ArithmeticException("Unknown Symbol $symbol")
        }

        addElement(OpElement(op))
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
        TODO("Numbers don't yet support variables")
    }
}

private fun List<Element>.mergeElements(): Number {
    TODO("Merging parsed elements not yet implemented.")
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
