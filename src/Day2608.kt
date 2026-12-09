import kotlin.math.sqrt

fun main() {

    fun part1(input: List<String>): String {
        var seed = input[0].split(":")[1].trim()
        val passwordStart = input[1].split(":")[1].trim().toInt()
        val passwordLength = input[2].split(":")[1].trim().toInt()
        var index = 0
        var numberOfCopiedChars = 1
        while(seed.length < (passwordStart + passwordLength)){
            seed += seed.substring(index, index + numberOfCopiedChars).reversed()
            numberOfCopiedChars++
            index++
        }
        println(seed)
        return seed.substring(passwordStart - 1 , passwordStart + passwordLength - 1)
    }
    fun findCharForPosition(seed: String, numberOfCopiedChars: Long, index: Long, maxStringSequenceLength: Long, position: Long) : Char {
        var maxLength = maxStringSequenceLength
        var copiedCharNumber = numberOfCopiedChars
        var i = index
        var pos = position
        var previousLength = maxLength
        while (pos > seed.length) {
            val copiedChars = copiedCharNumber - 1
            previousLength = maxLength - copiedChars

            if (pos > previousLength) {
                val originalIndex = i - 1 + copiedChars - (pos - previousLength)
                pos = originalIndex + 1
            }
            maxLength = previousLength
            copiedCharNumber--
            i--
        }
       return seed[(pos - 1).toInt()]

    }
    fun part2(input: List<String>): String {
        val seed = input[0].split(":")[1].trim()
        var seedLength = seed.length.toLong()
        val passwordStart = input[1].split(":")[1].trim().toLong()
        val passwordLength = input[2].split(":")[1].trim().toLong()
        var index = 0L
        var numberOfCopiedChars = 1L
        while(seedLength < passwordStart + passwordLength - 1){
            seedLength += numberOfCopiedChars++
            index++
        }
        println(findCharForPosition(seed, numberOfCopiedChars, index, seedLength, passwordStart))
        val lastPasswordIndex = passwordStart + passwordLength - 1
        var currentPasswordStart = passwordStart
        var password  =""
        while (currentPasswordStart <= lastPasswordIndex) {
            password += findCharForPosition(seed, numberOfCopiedChars, index, seedLength, currentPasswordStart++).toString()
        }

        return password
    }


    val input = readInput("Day2608")
   // part1(input).println()
    part2(input).println()
}