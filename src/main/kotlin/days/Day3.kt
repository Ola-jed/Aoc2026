package days

import kotlin.math.abs

class Day3 : Day {
    override val number: Int
        get() = 3

    override fun part1(): String {
        // Every time we get to a '#' — index (i, j) — we start iterating on the same line, after i
        // As soon as we find a '#', store the index difference as sideLength
        // Check if there is a '#' at (i + sideLength) and
        // (Check the indices are valid before accessing)

        val grid = Utils.getInputAsLines(number)
        val (rows, cols) = (grid.size to grid[0].length)
        var squares = 0

        for (i in 0..<rows) {
            for (j in 0..<cols) {
                val current = grid[i][j]

                if (current == '#') {
                    // Check for the remaining items on the line
                    for (nj in j + 1..<cols) {
                        if (grid[i][nj] == '#' && defineSquare((i to j), (i to nj), grid, rows, cols)) {
                            squares++
                        }
                    }
                }
            }
        }

        return squares.toString()
    }

    override fun part2(): String {
        val grid = Utils.getInputAsLines(number)
        val (rows, cols) = (grid.size to grid[0].length)
        var squares = 0

        for (i in 0..<rows) {
            for (j in 0..<cols) {
                val current = grid[i][j]

                if (current == '#') {
                    for(ni in i..<rows) {
                        for(nj in 0..<cols) {
                            if(nj <= j) {
                                continue // Skip, we are looking for '#' signs at the right of the current one
                            }

                            if (grid[ni][nj] == '#' && defineSquare2((i to j), (ni to nj), grid, rows, cols)) {
                                squares++
                            }
                        }
                    }
                }
            }
        }

        return squares.toString()
    }

    private fun defineSquare(
        topLeft: Pair<Int, Int>,
        topRight: Pair<Int, Int>,
        grid: List<String>,
        rows: Int,
        cols: Int
    ): Boolean {
        val bottomLeft = (topLeft.first + (topRight.second - topLeft.second) to topLeft.second)
        val bottomRight = (topLeft.first + (topRight.second - topLeft.second) to topRight.second)

        if ((bottomLeft.first !in 0..<rows)
            || (bottomRight.first !in 0..<rows)
            || (bottomLeft.second !in 0..<cols)
            || (bottomRight.second !in 0..<cols)
        ) {
            return false
        }


        return grid[bottomLeft.first][bottomLeft.second] == '#' && grid[bottomRight.first][bottomRight.second] == '#'
    }

    private fun defineSquare2(
        topLeft: Pair<Int, Int>,
        topRight: Pair<Int, Int>,
        grid: List<String>,
        rows: Int,
        cols: Int
    ): Boolean {
        val di = abs(topLeft.first - topRight.first)
        val dj = abs(topLeft.second - topRight.second)

        val bottomLeft = (topLeft.first + dj to topLeft.second - di)
        val bottomRight = (bottomLeft.first + di to bottomLeft.second + dj)

        if ((bottomLeft.first !in 0..<rows)
            || (bottomRight.first !in 0..<rows)
            || (bottomLeft.second !in 0..<cols)
            || (bottomRight.second !in 0..<cols)
        ) {
            return false
        }


        return grid[bottomLeft.first][bottomLeft.second] == '#' && grid[bottomRight.first][bottomRight.second] == '#'
    }
}