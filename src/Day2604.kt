

import kotlin.math.sqrt

fun main() {

    fun getAllPatterns(barcode: String) : List<String> {
        val colors = listOf("r", "o", "y", "g", "b", "v")
        var patterns = mutableListOf(barcode)
        val result = mutableMapOf<String, List<String>>()
        for (i in barcode.indices) {
            if (barcode[i] == '?') {
                val newPatterns = mutableListOf<String>()
                for (currentPattern in patterns) {
                    for (color in colors) {
                        val newPattern = currentPattern.replaceRange(
                            i,
                            i + 1,
                            color
                        )
                        newPatterns.add(newPattern)
                    }
                }
                patterns = newPatterns
            }
        } 
        return patterns
    }
    fun isRepeatingPattern(pattern: String): Boolean {
        for (length in 1..pattern.length / 2) {
            if (pattern.length % length != 0) {
                continue
            }
            val sequence = pattern.substring(0, length)
            val repeated = sequence.repeat(pattern.length / length)
            if (repeated == pattern) {
                return true
            }
        }

        return false
    }
    fun getMinValueOfPattern(pattern: String): Int {
    for (length in 1..pattern.length) {
        val instructions = pattern.substring(0, length)
        val repeated = instructions.repeat(pattern.length / length + 1)
        if (repeated.startsWith(pattern)) {
            return length
        }
    }

    return pattern.length
}

    fun part1(input: List<String>): Int {
        val colors = listOf("r", "o", "y", "g", "b", "v")

        return input.sumOf{ barcode -> 
            if (barcode.all { it == '?' }) {
                return@sumOf 1
            }
            val fixedLetters = barcode.filter { it != '?' }.toSet()
            if (fixedLetters.size <= 1) {
                return@sumOf 1
            }
            val patterns = getAllPatterns(barcode)
            val minCount =  patterns.minOf { pattern ->
                getMinValueOfPattern(pattern)
            }
            return@sumOf minCount
        }
    }
    fun part2(input: List<String>): Int {
        val flatInput = input.joinToString("")
        return part1(listOf(flatInput))
    }

    val input = readInput("Day2604")
    part1(input).println()
    part2(input).println()
}