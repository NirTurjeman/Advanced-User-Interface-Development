package com.example.common.util

fun isNotEmpty(value: String): Boolean = value.trim().isNotEmpty()

fun areFieldsNotEmpty(vararg values: String): Boolean {
    return values.all { isNotEmpty(it) }
}
