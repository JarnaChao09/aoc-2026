import kotlin.text.toInt

private sealed interface ButtonType {
    fun transform(current: String): String
}

private data class Number(val value: Int) : ButtonType {
    override fun transform(current: String) = if (current == "0") "$value" else "$current$value"
}
private data class Multiply(val value: Int) : ButtonType {
    override fun transform(current: String) = "${current.toInt() * value}"
}
private data class Divide(val value: Int) : ButtonType {
    override fun transform(current: String): String = "${current.toInt() / value}"
}
private data class Convert(val before: String, val after: String) : ButtonType {
    override fun transform(current: String) = current.replace(before, after)
}
private data object Octal : ButtonType {
    override fun transform(current: String) = current.toInt().toString(radix = 8)
}
private data object Backspace : ButtonType {
    override fun transform(current: String) = current.dropLast(1).takeIf { it.isNotEmpty() } ?: "0"
}

fun main() {
    val testInput = "[9] [*9] [/2] [1->9] [oct] [bksp]"

    val input = readInput("Day05").single()

    fun String.toButtons(): List<ButtonType> = drop(1)
        .dropLast(1)
        .split("] [")
        .map {
            when {
                it == "oct" -> Octal
                it == "bksp" -> Backspace
                it.startsWith("*") -> Multiply(it.drop(1).toInt())
                it.startsWith("/") -> Divide(it.drop(1).toInt())
                "->" in it -> it.split("->").let { inner ->
                    Convert(inner[0], inner[1])
                }
                else -> Number(it.toInt())
            }
        }

    fun part1(buttons: List<ButtonType>): Int {
        var possibleValues = setOf("0")
        repeat(3) {
            possibleValues = buildSet {
                for (button in buttons) {
                    for (value in possibleValues) {
                        add(button.transform(value))
                    }
                }
            }
        }

        return possibleValues.sumOf { it.toInt() }
    }

    fun part2(buttons: List<ButtonType>): Int {
        var possibleValues = setOf("0")
        val finals = mutableSetOf<String>()
        while (possibleValues.isNotEmpty()) {
            possibleValues = buildSet {
                for (button in buttons) {
                    for (value in possibleValues) {
                        val next = button.transform(value)
                        if (next.length <= 4) {
                            if (next !in finals) {
                                add(next)
                            }
                            finals.add(next)
                        } else {
                            finals.add(value)
                        }
                    }
                }
            }
        }

        return finals.sumOf { it.toInt() }
    }

    part1(testInput.toButtons()).println()
    part1(input.toButtons()).println()

    part2(testInput.toButtons()).println()
    part2(input.toButtons()).println()
}