fun main() {
    /*
    fun List<String>.process(): List<Int> = groupingBy {
        it.toInt()
    }
        .eachCount()
        .entries
        .sortedBy {
            it.value
        }.map(Map.Entry<Int, *>::key)

    fun part1(input: List<String>): Int {
        return input.process().takeLast(3).product()
    }

    fun part2(input: List<String>): Int {
        return input.process().take(3).product()
    }
     */
    fun List<String>.process(truncation: List<Int>.() -> List<Int>): Int =
        groupingBy { it.toInt() }
            .eachCount()
            .entries
            .sortedBy { it.value }
            .map(Map.Entry<Int, *>::key)
            .truncation()
            .product()

    fun part1(input: List<String>): Int = input.process { takeLast(3) }

    fun part2(input: List<String>): Int = input.process { take(3) }

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
