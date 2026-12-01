fun main() {
    
    fun part1(input: List<String>, sortByDescending: Boolean = true): Long {
        val result = input
            .groupingBy { it }
            .eachCount().entries
            .let {
                if (sortByDescending) {
                    it.sortedByDescending { entry -> entry.value }
                } else {
                    it.sortedBy { entry -> entry.value }
                }
            }
            .take(3)
            .map{ it.key.toLong() }
            .reduce { finalValue, id -> finalValue * id }
        return result
    }
    fun part2(input: List<String>): Long {
       return part1(input, false)
    }
    val input = readInput("Day2601")
    part1(input).println()
    part2(input).println()
}