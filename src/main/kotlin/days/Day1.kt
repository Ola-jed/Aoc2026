package days

class Day1 : Day {
    override val number: Int
        get() = 1

    override fun part1(): String {
        return productOf(true)
    }

    override fun part2(): String {
        return productOf(false)
    }

    private fun productOf(mostCommon: Boolean): String {
        val numbers = Utils.getInputAsLines(number)
            .map { it.toInt() }
        val counter = mutableMapOf<Int, Int>()
        for (i in numbers) {
            counter[i] = counter.getOrDefault(i, 0) + 1
        }

        return counter.toList()
            .sortedBy { if (mostCommon) -1 * it.second else it.second }
            .take(3)
            .map { it.first }
            .reduce(Int::times)
            .toString()
    }
}