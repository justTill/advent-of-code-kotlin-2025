import kotlin.math.sqrt
import com.microsoft.z3.*

fun main() {

    data class Position(val row: Int, val col: Int)
    fun getPositionsOfRobotsAndShelters(region: List<String>): Map<Char, List<Position>> {
        val positions = mutableMapOf<Char, MutableList<Position>>()

        region.forEachIndexed { row, line ->
            line.forEachIndexed { col, char ->
                if (char == '@' || char == 'S') {
                    positions.getOrPut(char) { mutableListOf() }
                        .add(Position(row, col))
                }
            }
        }
        return positions
    }
    fun bfs(region: List<String>, start: Position, shelters: List<Position>): Map<Position, Int> {
        val visited = mutableSetOf(start)
        val queue = ArrayDeque<Position>()
        val distances = mutableMapOf(start to 0)
        val directions = listOf(
            Position(-1, 0), // Oben
            Position(1, 0),  // Unten
            Position(0, -1), // Links
            Position(0, 1)   // Rechts
        )
        queue.add(start)
        while (queue.isNotEmpty()) {
            val currentPosition = queue.removeFirst()
            if (shelters.all { it in distances }) {
                break
            }
            for (direction in directions) {
                val nextPosition = Position(
                    currentPosition.row + direction.row,
                    currentPosition.col + direction.col
                )
                val isInside = nextPosition.row in region.indices && nextPosition.col in region[nextPosition.row].indices
                if (isInside) {
                    val field = region[nextPosition.row][nextPosition.col]
                    if (field == '.' || field == 'S') {
                        if (nextPosition !in visited) {
                            visited.add(nextPosition)
                            queue.add(nextPosition)
                            distances[nextPosition] = distances.getValue(currentPosition) + 1
                        }
                    }
                }
            }
        }
        return distances.filterKeys { it in shelters }
    }

    fun getRegions(input: List<String>): List<List<String>> {
        val regions = mutableListOf<List<String>>()
        var currentRegion = mutableListOf<String>()

        input.forEach { line ->
            if (line.isBlank()) {
                if (currentRegion.isNotEmpty()) {
                    regions.add(currentRegion)
                    currentRegion = mutableListOf()
                }
            } else {
                currentRegion.add(line)
            }
        }
        if (currentRegion.isNotEmpty()) {
            regions.add(currentRegion)
        }
        return  regions
    }
    fun findMinimumDistance(
        distancesByRobot: List<Map<Position, Int>>
    ): Int {
        Context().use { ctx ->
            val optimizer = ctx.mkOptimize()
            val assignments = distancesByRobot.mapIndexed { robotIndex, distances ->
                distances.keys.associateWith { shelter ->
                    ctx.mkBoolConst("robot_${robotIndex}_shelter_${shelter.row}_${shelter.col}")
                }
            }
            assignments.forEach { robotAssignments ->
                optimizer.Add(
                    ctx.mkPBEq(
                        IntArray(robotAssignments.size) { 1 },
                        robotAssignments.values.toTypedArray(),
                        1
                    )
                )
            }
            val shelters = distancesByRobot.flatMap { it.keys }.distinct()
            shelters.forEach { shelter ->
                val robotsForShelter = assignments.mapNotNull { it[shelter] }

                optimizer.Add(
                    ctx.mkPBLe(
                        IntArray(robotsForShelter.size) { 1 },
                        robotsForShelter.toTypedArray(),
                        1
                    )
                )
            }
            val costs = distancesByRobot.flatMapIndexed { robotIndex, distances ->
                distances.map { (shelter, distance) ->
                    ctx.mkITE(
                        assignments[robotIndex].getValue(shelter),
                        ctx.mkInt(distance),
                        ctx.mkInt(0)
                    ) as ArithExpr<*>
                }
            }

            val totalDistance = ctx.mkAdd(*costs.toTypedArray())
            optimizer.MkMinimize(totalDistance)

            check(optimizer.Check() == Status.SATISFIABLE) {

            }

            val model = optimizer.model
            val result = model.eval(totalDistance, true) as IntNum

            return result.int
        }
    }

    fun part1(input: List<String>): Long {
        val regions = getRegions(input)

        return regions.map { region ->
            val positions = getPositionsOfRobotsAndShelters(region)
            val robots = positions['@'].orEmpty()
            val shelters = positions['S'].orEmpty()

            val distancesByRobot = robots.map { robot ->
                bfs(region, robot, shelters)
            }
            findMinimumDistance(distancesByRobot).toLong()
        }.reduce(Long::times)
    }
    fun part2(input: List<String>): Int {
        return 0
    }


    val input = readInput("Day2610")
    part1(input).println()
    part2(input).println()
}