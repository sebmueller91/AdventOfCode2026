private const val DAY = 1

fun main() {
    fun part1(input: List<String>): Int {
        return input.parse()
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    val testInput = readInput("Day${DAY.toDayString()}_test")
    check(part1(testInput) == 186276)

    val input = readInput("Day${DAY.toDayString()}")
    part1(input).println()
    part2(input).println()
}

private fun List<String>.parse(): List<Int> = this.map {it.toInt()}