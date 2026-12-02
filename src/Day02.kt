fun main() {
    val cycle = mapOf(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5,
    )

    fun distance(program: String): Int {
        var ret = 0
        var curr = 0
        for (color in program) {
            val next = cycle[color]!!

            ret += (next - curr).mod(6).takeIf { it != 0 } ?: 6
            curr = next
        }

        return ret
    }

    fun rearrange(program: String): Int {
        var curr = 0
        var ret = 0
        val remaining = run {
            val map = mutableMapOf<Char, Int>()
            for (color in program) {
                map[color] = map.getOrDefault(color, 0) + 1
            }
            map
        }

        while (remaining.isNotEmpty()) {
            val maxDist = remaining.keys.maxBy { color -> (cycle[color]!! - curr).mod(6).takeIf { it != 0 } ?: 6 }
            ret += (cycle[maxDist]!! - curr).mod(6).takeIf { it != 0 } ?: 6
            curr = cycle[maxDist]!!

            remaining[maxDist] = remaining[maxDist]!! - 1

            if (remaining[maxDist] == 0) {
                remaining.remove(maxDist)
            }
        }

        return ret
    }

    val part1TestInputs = readInput("Day02_test")
    val part2TestInputs = readInput("Day02_test2")
    val input = readInput("Day02").single()

    part1TestInputs.forEach {
        println(distance(it))
    }

    distance(input).println()

    part2TestInputs.forEach {
        println(rearrange(it))
    }

    rearrange(input).println()
}