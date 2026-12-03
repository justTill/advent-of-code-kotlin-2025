fun main() {

    fun part1(input: List<String>): Int {
        val trees = input.flatMapIndexed { y, row ->
            row.mapIndexedNotNull { x, char ->
                if (char == '#') Pair(x, y) else null
            }
        }.toSet()
        println(trees)
        val squares =trees.sumOf { topLeft ->
            trees.count { topRight ->
                if (topRight.second != topLeft.second || topRight.first <= topLeft.first) {
                    false
                } else {
                    val distance = topRight.first - topLeft.first
                    val bottomLeft = Pair(
                        topLeft.first,
                        topLeft.second + distance
                    )
                    val bottomRight = Pair(
                        topRight.first,
                        topRight.second + distance
                    )
                    bottomLeft in trees && bottomRight in trees
                }
            }
        }
        return squares
    }
    fun part2(input: List<String>): Int {
       return 0
    }

    val input = readInput("Day2603")
    part1(input).println()
    part2(input).println()
}