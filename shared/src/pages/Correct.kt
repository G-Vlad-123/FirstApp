package com.example.firstapp.pages

enum class Correct {
    Yes, No;

    fun isCorrect() = this == Yes
    fun isIncorrect() = this == No

    companion object {
        fun Boolean.toCorrect() = if (this) Yes else No
    }
}