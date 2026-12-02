fun main() {
    fun getDistanceMap(colors: String): MutableMap<String, Int> {
        val distances = mutableMapOf<String, Int>()
        for (from in colors.indices) {
            for (to in colors.indices) {
                val distance = if (to > from) {
                    to - from
                } else {
                    colors.length - from + to
                }

                distances["${colors[from]}${colors[to]}"] = distance
            }
        }
        return distances
    }
    fun part1(input: List<String>): Int {
        val distances = getDistanceMap("roygbv")
        val program = input.first().toList()
        var current = "r".toCharArray().first()
        var totalDistance = 0
        for (next in program) {
            totalDistance += distances["$current$next"]!!
            current = next
        }
        return totalDistance
    }
    fun sortProgram(program: String, order: String): String {
        val counts = program
            .groupingBy { it }
            .eachCount()

        return order
            .flatMap { color ->
                List(counts[color] ?: 0) { color }
            }
            .joinToString("")
    }
    fun part2(input: List<String>): Int {
       val sortedProgram = sortProgram(input.first(), "rvbgyo")
       return part1(listOf(sortedProgram))
    }

    val input = readInput("Day2602")
    part1(input).println()
    part2(input).println()
}