package com.example.core

enum class AppLanguage(val code: String, val displayLabel: String) {
    HINGLISH("hinglish", "Hinglish (Hindi + English)"),
    ENGLISH("english", "English"),
    HINDI("hindi", "हिन्दी (Hindi)");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: HINGLISH
    }
}

fun tr(language: AppLanguage, hinglish: String, english: String, hindi: String): String =
    when (language) {
        AppLanguage.HINGLISH -> hinglish
        AppLanguage.ENGLISH -> english
        AppLanguage.HINDI -> hindi
    }
