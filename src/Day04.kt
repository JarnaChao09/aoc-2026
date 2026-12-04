@OptIn(ExperimentalStdlibApi::class)
fun main() {
    val testInput = """
        rgbrgbrgbr
        ?rv
        o??v???y
        ??bg?v??
        ??b?????
        ???
    """.trimIndent().lines()
    val testInput2 = """
        rro??
        ?g
        ?g???
        ??r?????
        ??g?
        ??
        yy?v?o
        ???v
        b?g??
        ?y??v?or
        ????r?o
        ??
        ?????
        ?r??v?r
    """.trimIndent().lines()
    val input = readInput("Day04")

    fun List<String>.transpose(): List<String> {
        val columnCount = this[0].length
        val ret = MutableList(columnCount) { "" }

        forEach { row ->
            row.forEachIndexed { index, c ->
                ret[index] += c
            }
        }

        return ret.toList()
    }

    fun part1(input: List<String>): Int {
        return input
            .sumOf { barcode ->
                (1..barcode.length).find { possibleLength ->
                    (0..possibleLength).all { column ->
                        (column..<barcode.length).step(possibleLength).mapNotNull {
                            barcode[it].takeIf { c -> c != '?' }
                        }.allEqual()
                    }
                } ?: barcode.length
            }
    }

    fun part1Matrix(input: List<String>): Int {
        return input
            .sumOf { barcode ->
                (1..barcode.length).find { possibleLength ->
                    barcode
                        .chunked(possibleLength)
                        .transpose()
                        .all { column ->
                            column
                                .asSequence()
                                .filter { it != '?' }
                                .allEqual()
                        }
                } ?: barcode.length
            }
    }

    fun part2(input: List<String>): Int {
        return part1(listOf(input.joinToString("", "", "")))
    }

    fun part2Matrix(input: List<String>): Int {
        return part1Matrix(listOf(input.joinToString("", "", "")))
    }

    part1(testInput).println()
    part1Matrix(testInput).println()
    part1(input).println()
    part1Matrix(input).println()

    part2(testInput2).println()
    part2Matrix(testInput2).println()
    part2(input).println()
    part2Matrix(input).println()
}