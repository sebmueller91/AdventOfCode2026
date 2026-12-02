import java.math.BigInteger

private const val DAY = 1

fun main() {
    fun part1(input: List<String>): BigInteger {
        val list = input.map { it.toLong() }
        val occurences = list.map { element -> list.count { it == element } }
        val threeMaxOccurences = occurences
            .distinct()
            .sortedByDescending { it }
            .take(3)
        threeMaxOccurences.print("Indices")

        list
            .filterIndexed { index, _ -> threeMaxOccurences.contains(occurences[index]) }
            .distinct().print("entries")

        return list
            .filterIndexed { index, _ -> threeMaxOccurences.contains(occurences[index]) }
            .filter { it != 0L }
            .distinct()
            .fold(BigInteger.ONE) { acc, number -> acc * number.toBigInteger() }
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    val testInput = readInput("Day${DAY.toDayString()}_test")
    check(part1(testInput) == 186276.toBigInteger())

    val input = readInput("Day${DAY.toDayString()}")
    part1(input).println()
//    part2(input).println()
}