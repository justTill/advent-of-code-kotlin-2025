fun main() {
    
    fun getMap(input: List<String>): MutableMap<Int, MutableSet<Int>> {
        val map = mutableMapOf<Int, MutableSet<Int>>()
        for (row in input) {
            val splittedInput= row.split("-")
            val inputLight = splittedInput[0].toInt()
            map.putIfAbsent(inputLight, mutableSetOf())

            for(light in splittedInput[1].split(",")){
                val intLight = light.toInt()
                map.getValue(inputLight).add(intLight)
                map.putIfAbsent(intLight, mutableSetOf())
                map.getValue(intLight).add(inputLight)
            }
        }
        return map
    }
    fun getDistanceToEverOtherNode(start: Int, map: MutableMap<Int, MutableSet<Int>>): MutableMap<Int, Int> {
        val distances = mutableMapOf<Int,Int>()
        val queue = ArrayDeque<Int>()
        queue.add(start)
        distances.putIfAbsent(start, 0)
        //queue = 7
        //distanzes = (7 /0)
    
        //loopt 1
        ////neighbors noch in distances/visited
        ///queue (8,5)
        ///distanze von 7 zu 8 ist eins -> 8 = 1
        ///distanze von 7 zu 5 ist eins -> 5 = 1

        ///loop2
        //neightbors von 8 (first in queue)
        /// 7, 6, 3
        /// 7 haben wir uns schon angeschaut (ist unser start  = 0)
        ///daher schauen wir uns 6 an
        /// neighbors von 6 sind = 9,8,1,5
        /// distanz 6 -> 9 => (distanz von 7 -> 8 + 1 weil von von 6 dann zu 9 ist eins = 6 = 2
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            for(neighbor in map.getValue(current)) {
                if(!distances.containsKey(neighbor)){
                    distances[neighbor] = distances.getValue(current) +1
                    queue.add(neighbor)
                }

            }
        }
        return distances
    }

    fun part1(input: List<String>): Int {
        val map = getMap(input)
        val distancesMap = mutableMapOf<Int, Int>()
        map.forEach { entry ->
            val maxDistance = getDistanceToEverOtherNode(entry.key, map).maxOf {it.value}
            distancesMap.putIfAbsent(entry.key, maxDistance)
        }
        val minimalEntry = distancesMap.minByOrNull { it.value }
        println (minimalEntry)
        return minimalEntry?.key ?: 0
    }
    fun part2(input: List<String>): Int {
       return 2
    }
    val input = readInput("Day2606")
    part1(input).println() 
    part2(input).println()
}