package days

class Day4 : Day {
    override val number: Int
        get() = 4

    override fun part1(): String {
        val lines = Utils.getInputAsLines(number)
        return lines
            .sumOf(::getMinimumWindowSize)
            .toString()
    }

    override fun part2(): String {
        val lines = Utils.getInputAsLines(number)
        val content = lines.joinToString("") { it }
        return getMinimumWindowSize(content).toString()
    }

    fun getMinimumWindowSize(line: String): Int {
        for (windowSize in 1..<line.length) {
            val windows = line.windowed(windowSize, windowSize, true)
            val pattern = windows[0].toCharArray()

            if ((1..windows.lastIndex).all { i -> isWindowMatch(pattern, windows[i]) }) {
                return windowSize
            }
        }
        return line.length
    }

    private fun isWindowMatch(pattern: CharArray, window: String): Boolean {
        for (charIndex in window.indices) {
            if (pattern[charIndex] != window[charIndex] && window[charIndex] != '?') {
                if (pattern[charIndex] == '?') {
                    pattern[charIndex] = window[charIndex]
                } else {
                    return false
                }
            }
        }

        return true
    }
}