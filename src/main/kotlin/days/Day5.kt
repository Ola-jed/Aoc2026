package days

import Utils

class Day5 : Day {
    override val number: Int
        get() = 5

    override fun part1(): String {
        val combinations = Button.combine(parseButtons(Utils.getInput(number)))
        val distinctValues = mutableSetOf<Int>()
        for (combination in combinations) {
            distinctValues.add(Button.apply(0, combination))
        }

        return distinctValues.sum().toString()
    }

    override fun part2(): String {
        val values = Button.combine2(parseButtons(Utils.getInput(number)))
        return values.sum().toString()
    }

    private fun parseButtons(input: String): List<Button> {
        return Regex("""\[.*?]""")
            .findAll(input.replace(" ", ""))
            .map { Button.buildButton(it.value) }
            .toList()
    }
}

sealed class Button {
    data class Append(val value: Int) : Button()
    data class Multiplication(val value: Int) : Button()
    data class Division(val value: Int) : Button()
    data class Replacement(val old: Int, val new: Int) : Button()
    object Octal : Button()
    object Backspace : Button()

    companion object {
        fun buildButton(rawInput: String): Button {
            return when {
                rawInput == "[bksp]" -> Backspace
                rawInput == "[oct]" -> Octal
                rawInput[0] == '[' && rawInput[2] == ']' && rawInput.length == 3 -> Append(rawInput[1].digitToInt())
                rawInput[1] == '*' -> Multiplication(rawInput[2].digitToInt())
                rawInput[1] == '/' -> Division(rawInput[2].digitToInt())
                rawInput.contains("->") -> Replacement(rawInput[1].digitToInt(), rawInput[4].digitToInt())
                else -> throw Exception()
            }
        }

        fun apply(initial: Int, buttons: List<Button>): Int {
            var current = initial
            for (button in buttons) {
                try {
                    when (button) {
                        is Backspace -> current /= 10
                        is Octal -> current = current.toString(8).toInt()
                        is Append -> current = (current.toString() + button.value).toInt()
                        is Multiplication -> current *= button.value
                        is Division -> current /= button.value
                        is Replacement -> {
                            val str = current.toString()
                            current = str.replace(button.old.toString(), button.new.toString()).toInt()
                        }
                    }
                } catch (_: Exception) {
                    // Forget
                }
            }

            return current
        }

        fun combine(items: List<Button>, maxSize: Int = 3): List<List<Button>> {
            val result = mutableListOf<List<Button>>()

            fun dfs(current: MutableList<Button>) {
                if (current.isNotEmpty()) {
                    result.add(current.toList())
                }

                if (current.size == maxSize) {
                    return
                }

                for (item in items) {
                    current.add(item)
                    dfs(current)
                    current.removeAt(current.lastIndex)
                }
            }

            dfs(mutableListOf())
            return result
        }

        fun combine2(items: List<Button>): Set<Int> {
            val results = mutableSetOf<Int>()
            val visited = mutableSetOf<Int>()

            fun dfs(current: Int) {
                if (current !in 0..9999) return
                if (!visited.add(current)) return

                results.add(current)

                for (button in items) {
                    val next = apply(current, listOf(button))
                    if (next in 0..9999) {
                        dfs(next)
                    }
                }
            }

            dfs(0)
            return results
        }
    }
}