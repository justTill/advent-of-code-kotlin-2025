import kotlin.math.sqrt

fun main() {
    fun getTree(input: List<String>) : Set<Pair<Int, Int>> {
        return  input.flatMapIndexed { y, row ->
            row.mapIndexedNotNull { x, char ->
                if (char == '#') Pair(x, y) else null
            }
        }.toSet()
    }

    fun part1(input: List<String>): Int {
        val trees = getTree(input)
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
        val allPairs = getTree(input)
        val allPairsToAllOtherPairs = allPairs.flatMap { start ->
            allPairs
                .filter { end -> start != end }
                .map { end -> start to end }
        }
        val squares = allPairsToAllOtherPairs.mapNotNull { (start, end) ->
            //Strecke zwischen x und y berechnen
            val dx = end.first - start.first
            val dy = end.second - start.second
            // Vektor um 90 Grad nach links drehen:
            // (dx, dy) -> (-dy, dx)
            val rotatedX = -dy
            val rotatedY = dx
            // Die beiden noch fehlenden Ecken des Quadrats berechnen
            val corner3 = Pair(
                start.first + rotatedX,
                start.second + rotatedY
            )
            val corner4 = Pair(
                end.first + rotatedX,
                end.second + rotatedY
            )
            // Sind in den Positionen auch #
            if (corner3 in allPairs && corner4 in allPairs) {
                //sind alle 4 ecken # ist es ein Quadrat und für können es als Set speichern, damit wir sachen nicht doppelt speichern
                setOf(start, end, corner3, corner4)
            } else {
                null
            }
        }.toSet()
       return squares.size
    }

    val input = readInput("Day2603")
    part1(input).println()
    part2(input).println()
}