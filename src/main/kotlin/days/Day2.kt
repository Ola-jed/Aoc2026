package days

import kotlin.math.abs

class Day2 : Day {
    override val number: Int
        get() = 2

    private val colors = charArrayOf('r', 'o', 'y', 'g', 'b', 'v')

    override fun part1(): String {
        val content = Utils.getInput(number)
        var totalDistance = 0
        var lastUsed = 'r'

        for (c in content) {
            totalDistance += computeDistance(lastUsed, c)
            lastUsed = c
        }

        return totalDistance.toString()
    }

    override fun part2(): String {
        val content = Utils.getInput(number)
        val availableChars = content.toCharArray().toMutableList()
        var lastUsed = 'r'
        var totalDistance = 0

        while (availableChars.isNotEmpty()) {
            val selectedChar = availableChars
                .map { Pair(it, computeDistance(lastUsed, it)) }
                .maxBy { it.second }

            totalDistance += selectedChar.second
            lastUsed = selectedChar.first
            availableChars.remove(lastUsed)
        }

        return totalDistance.toString()
    }

    private fun computeDistance(x: Char, y: Char): Int {
        if (x == y) {
            return 6
        }

        val xIdx = colors.indexOf(x)
        val yIdx = colors.indexOf(y)
        val dist = abs(xIdx - yIdx)

        return if (yIdx > xIdx) {
            dist
        } else {
            6 - dist
        }
    }
}