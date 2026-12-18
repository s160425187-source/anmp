package com.mchzainuri.anmp.model

import androidx.databinding.InverseMethod

object Converter {
    @InverseMethod("stringToInt")
    @JvmStatic
    fun intToString(value: Int): String {
        return if (value == 0) "" else value.toString()
    }

    @JvmStatic
    fun stringToInt(value: String): Int {
        return value.toIntOrNull() ?: 0
    }
}