package com.petmatch.util

inline fun <reified T : Enum<T>> enumValueOrNull(value: String?): T? {
    if (value.isNullOrBlank()) return null
    return enumValues<T>().firstOrNull { it.name.equals(value, ignoreCase = true) }
}

inline fun <reified T : Enum<T>> enumValueOrThrow(value: String, field: String): T {
    return enumValues<T>().firstOrNull { it.name.equals(value, ignoreCase = true) }
        ?: throw IllegalArgumentException("Valor inválido para $field: $value")
}
