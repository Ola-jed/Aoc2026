package days

import Utils

class Day8 : Day {
    override val number: Int
        get() = 8

    override fun part1(): String {
        val lines = Utils.getInputAsLines(number)
        val seed = lines[0].split(' ').last()
        val start = lines[1].split(' ').last().toLong()
        val length = lines[2].split(' ').last().toInt()
        return getPassword(seed, start, length)
    }

    override fun part2(): String {
        val lines = Utils.getInputAsLines(number)
        val seed = lines[0].split(' ').last()
        val start = lines[1].split(' ').last().toLong()
        val length = lines[2].split(' ').last().toInt()
        return getPassword(seed, 100000000000000 + start, length) // Won't work
    }

    private fun getPassword(seed: String, start: Long, length: Int): String {
        var password = seed
        var step = 1

        while (password.length.toLong() < start + length) {
            password = generatePassword(password, step)
            step++
        }

        return password.substring(
            (start - 1).toInt(),
            (start - 1 + length).toInt()
        )
    }

    private fun generatePassword(current: String, step: Int): String {
        return current + current.substring(step - 1, step - 1 + step).reversed()
    }
}
