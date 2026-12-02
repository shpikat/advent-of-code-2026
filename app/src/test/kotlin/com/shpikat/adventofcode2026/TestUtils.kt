package com.shpikat.adventofcode2026

fun readPuzzleInput(clazz: Class<out Any>): String = readFileAsLatin1String(clazz.simpleName.lowercase() + "_input.txt")

fun readFileAsLatin1String(filename: String): String =
    String(
        requireNotNull(object {}.javaClass.getResource("/$filename")).readBytes(),
        Charsets.ISO_8859_1
    ).trimEnd()
