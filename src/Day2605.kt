import kotlin.math.sqrt

fun main() {
    fun getAllKombinations(buttons: List<String>, kombinationLength: Int) : List<List<String>> {
        val result = mutableListOf<List<String>>();
        val possibleStartingPoints = buttons.filter {it.startsWith("0->") || it.toIntOrNull() != null }
        println(possibleStartingPoints)
         for (startingPoint in possibleStartingPoints) {
            var currentCombinations = listOf(listOf(startingPoint))
            result.addAll(currentCombinations)
            repeat(kombinationLength - 1) {
                currentCombinations = currentCombinations.flatMap { combination ->
                    buttons.map { button ->
                        combination + button
                    }
                }

            result.addAll(currentCombinations)
            }
        }
        return result
    }
   fun applyButton(value: String, button: String): String {
        val result = value
        val newResult = when {
            Regex("""\*[0-9]""").matches(button) -> (result.toInt() * button.split("*")[1].toInt()).toString()
            Regex("""/[0-9]""").matches(button) -> (result.toInt() / button.split("/")[1].toInt()).toString()
            Regex("""[0-9]""").matches(button) -> if (result == "0") button else result + button
            Regex("""[0-9]->[0-9]""").matches(button) -> result.replace(button[0], button[3])
            button == "bksp" -> result.dropLast(1).ifEmpty { "0" }
            button == "oct" -> result.toInt().toString(8)
            else -> throw IllegalArgumentException("Invalid button: $button")
        }

        return if (newResult.length <= 4) newResult else value
    }
    fun calculateButtonKombination (buttonPresses: List<String>) : Int{
        var result = "0"
        for (buttonPress in buttonPresses) {
            result = applyButton(result, buttonPress)
        }
        if( result != "0") {
           // println (result + ": " +buttonPresses)
        }
        return result.toInt()
    }
    fun part1(input: List<String>, kombinationLength: Int = 3): Int {
        val buttons = input[0].replace("[", "").replace("]", "").split(" ")
        val allKombinationsWithAValidStart = getAllKombinations(buttons, kombinationLength)
        return allKombinationsWithAValidStart.map { calculateButtonKombination(it) }.distinct().sum()
    }
    fun part2(input: List<String>): Int {
        val buttons = input[0]
        .replace("[", "")
        .replace("]", "")
        .split(" ")

        val visited = mutableSetOf("0")
        val queue = ArrayDeque<String>()

        queue.add("0")

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()

            for (button in buttons) {
                val next = applyButton(current, button)

                if (visited.add(next)) {
                    queue.add(next)
                }
            }
        }

        return visited.sumOf { it.toInt() }
    }

    val input = readInput("Day2605")
    part1(input).println()
    part2(input).println()
}