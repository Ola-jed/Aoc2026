package days

import Utils

class Day10 : Day {
    override val number: Int
        get() = 10

    private val directions = listOf((-1 to 0), (1 to 0), (0 to -1), (0 to 1))

    override fun part1(): String {
        val regions = readRegionsFromInput()
        return regions.map(::getInstructionCountForRegion)
            .fold(1L) { acc, it -> acc * it.toLong() }
            .toString()
    }

    override fun part2(): String {
        val regions = readRegionsFromInput()
        return regions.map(::getInstructionCountForRegionPart2)
            .fold(1L) { acc, it -> acc * it.toLong() }
            .toString()
    }

    private fun readRegionsFromInput(): List<List<String>> {
        val content = Utils.getInputAsLinesNoTrim(number)
        val regions = mutableListOf<List<String>>()
        var current = mutableListOf<String>()

        for (line in content) {
            if (line.isBlank()) {
                // Save the current region
                regions.add(current.toList())
                current = mutableListOf()
            } else {
                current.add(line)
            }
        }

        if (current.isNotEmpty()) {
            regions.add(current.toList())
        }

        return regions
    }

    private fun getInstructionCountForRegion(region: List<String>): Int {
        val positionsOfRobotsToProcess = mutableListOf<Pair<Int, Int>>()
        for ((i, line) in region.withIndex()) {
            for ((j, char) in line.withIndex()) {
                if (char == '@') {
                    positionsOfRobotsToProcess.add(i to j)
                }
            }
        }

        var instructionCount = 0
        for (robotPosition in positionsOfRobotsToProcess) {
            val queue = ArrayDeque<Triple<Int, Int, Int>>()
            val visited = mutableSetOf<Pair<Int, Int>>()

            queue.add(Triple(robotPosition.first, robotPosition.second, 0))
            visited.add(robotPosition)

            while (queue.isNotEmpty()) {
                val (row, col, distance) = queue.removeFirst()

                if (region[row][col] == 'S') {
                    instructionCount += distance
                    break
                }

                for ((di, dj) in directions) {
                    val newRow = row + di
                    val newCol = col + dj

                    if (newRow !in region.indices) {
                        continue
                    }

                    if (newCol !in region[newRow].indices) {
                        continue
                    }

                    val nextPosition = newRow to newCol

                    if (nextPosition in visited) {
                        continue
                    }

                    if (region[newRow][newCol] != '.' && region[newRow][newCol] != 'S') {
                        continue
                    }

                    visited.add(nextPosition)
                    queue.add(Triple(newRow, newCol, distance + 1))
                }
            }
        }

        return instructionCount
    }

    private fun getInstructionCountForRegionPart2(region: List<String>): Int {
        val initialState = mutableListOf<Pair<Int, Int>>()

        for ((i, line) in region.withIndex()) {
            for ((j, char) in line.withIndex()) {
                if (char == '@') {
                    initialState.add(i to j)
                }
            }
        }

        val queue = ArrayDeque<Pair<List<Pair<Int, Int>>, Int>>()
        val visited = mutableSetOf<List<Pair<Int, Int>>>()

        queue.add(initialState to 0)
        visited.add(initialState)

        while (queue.isNotEmpty()) {
            val (state, distance) = queue.removeFirst()

            if (state.all { (row, col) -> region[row][col] == 'S' }) {
                return distance
            }

            for (direction in directions) {
                val nextState = moveRobots(state, direction, region)

                if (visited.add(nextState)) {
                    queue.add(nextState to distance + 1)
                }
            }
        }

        return -1
    }

    private fun moveRobots(
        state: List<Pair<Int, Int>>,
        direction: Pair<Int, Int>,
        region: List<String>
    ): List<Pair<Int, Int>> {
        return state.map { (row, col) ->
            // Robots already on S stay there.
            if (region[row][col] == 'S') {
                return@map row to col
            }

            val newRow = row + direction.first
            val newCol = col + direction.second

            // Check boundaries.
            if (newRow !in region.indices || newCol !in region[newRow].indices) {
                return@map row to col
            }

            // Move only onto traversable cells.
            if (region[newRow][newCol] == '.' || region[newRow][newCol] == 'S') {
                newRow to newCol
            } else {
                row to col
            }
        }
    }
}
