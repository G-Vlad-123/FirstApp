package com.example.firstapp.pages

enum class Difficulty {
    Easy,
    Medium,
    Hard,
    ;

    override fun toString() = when (this) {
        Easy -> "Easy"
        Medium -> "Medium"
        Hard -> "Hard"
    }
}