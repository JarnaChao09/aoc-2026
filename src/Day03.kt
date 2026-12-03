private typealias Point = Pair<Int, Int>

fun main() {
    val input = readInput("Day03").map { it.map { c -> c == '#' } }

    // val input = """
    //     #######
    //     #######
    //     #######
    //     #######
    //     #######
    //     #######
    //     #######
    // """.trimIndent()
    //     .lines()
    //     .map {
    //         it.map { c -> c == '#' }
    //     }

    fun part1(grid: List<List<Boolean>>): Int {
        var count = 0

        fun check(r: Int, c: Int, size: Int): Boolean {
            return runCatching {
                grid[r][c] && grid[r][c + size] && grid[r + size][c] && grid[r + size][c + size]
            }.getOrNull() ?: false
        }

        for (r in grid.indices) {
            for (c in grid.indices) {
                repeat(grid.size) { s ->
                    count += check(r, c, s + 1).toInt()
                }
            }
        }

        return count
    }

    fun part2(grid: List<List<Boolean>>): Int {
        val points = buildSet {
            for (r in grid.indices) {
                for (c in grid.indices) {
                    if (grid[r][c]) {
                        add(r to c)
                    }
                }
            }
        }
        val found = mutableSetOf<Set<Point>>()

        for ((y, x) in points) {
            for (oy in 0 until grid.size - y) {
                for (ox in 1 until grid.size - x) {
                    val p1 = (y + oy) to (x + ox)
                    val p2 = (y + oy + ox) to (x + ox - oy)
                    val p3 = (y + ox) to (x - oy)

                    if (p1 in points && p2 in points && p3 in points) {
                        found.add(setOf(y to x, p1, p2, p3))
                    }
                }
            }
        }

        return found.size
    }

    part1(input).println()
    part2(input).println()
}
