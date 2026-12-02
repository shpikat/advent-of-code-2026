package com.shpikat.adventofcode2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Named
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource

class Day01Test {
    companion object {
        private val clazz = Day01::class.java

        private const val SAMPLE = """
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
"""

        private const val ANSWER_PART1_SAMPLE = "186276"
        private const val ANSWER_PART1_PUZZLE = "41573070"
        private const val ANSWER_PART2_SAMPLE = "193050"
        private const val ANSWER_PART2_PUZZLE = "171338496"

        @JvmStatic
        fun testDataForPart1() = listOf(
            Arguments.of(Named.named("sample", SAMPLE.trim()), ANSWER_PART1_SAMPLE),
            Arguments.of(Named.named("puzzle input", readPuzzleInput(clazz)), ANSWER_PART1_PUZZLE),
        )

        @JvmStatic
        fun testDataForPart2() = listOf(
            Arguments.of(Named.named("sample", SAMPLE.trim()), ANSWER_PART2_SAMPLE),
            Arguments.of(Named.named("puzzle input", readPuzzleInput(clazz)), ANSWER_PART2_PUZZLE),
        )
    }

    private val day = clazz.getDeclaredConstructor().newInstance()

    @ParameterizedTest()
    @MethodSource("testDataForPart1")
    fun testPart1(input: String, expected: String) {
        assertEquals(expected, day.solvePart1(input))
    }

    @ParameterizedTest
    @MethodSource("testDataForPart2")
    fun testPart2(input: String, expected: String) {
        assertEquals(expected, day.solvePart2(input))
    }
}
