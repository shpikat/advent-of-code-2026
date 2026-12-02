package com.shpikat.adventofcode2026

class Day01 {

    fun solvePart1(input: String): String {
        val answer = input
            .split("\n")
            .groupingBy { it.toInt() }
            .eachCount()
            .toList()
            .sortedBy { it.second }
            .asReversed()
            .take(3)
            .map { it.first }
            .reduce(Int::times)

        return answer.toString()
    }

    fun solvePart2(input: String): String {
        val answer = input
            .split("\n")
            .groupingBy { it.toInt() }
            .eachCount()
            .toList()
            .sortedBy { it.second }
            .take(3)
            .map { it.first }
            .reduce(Int::times)

        return answer.toString()
    }
}
