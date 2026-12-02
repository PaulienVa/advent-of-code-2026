package utils

import kotlin.io.path.Path
import kotlin.io.path.readText

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) =
    requireNotNull(object {}.javaClass.getResourceAsStream("/$name.txt")) {
        "Resource not found: $name.txt"
    }.bufferedReader().use { it.readText().trim().lines() }