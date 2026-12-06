package days

import Utils

typealias WiringDefinition = Map<Int, MutableSet<Int>>

class Day6 : Day {
    override val number: Int
        get() = 6

    override fun part1(): String {
        val graph = parse(Utils.getInputAsLines(number))
        val corners = graph.filterValues { it.size == 2 }.keys
        val gridSideLength = kotlin.math.sqrt(graph.size.toDouble()).toInt()
        val expectedDistance = gridSideLength - 1
        val distancesFromCorners = corners.map { bfs(it, graph) }
        val center = graph.keys.first { node ->
            distancesFromCorners.all { distances -> distances[node] == expectedDistance }
        }

        return center.toString()
    }

    override fun part2(): String {
        return ""
    }

    private fun parse(lines: List<String>): WiringDefinition {
        val graph = mutableMapOf<Int, MutableSet<Int>>()
        for (line in lines) {
            val (light, adjacentLights) = line.split("-")
            val lightId = light.toInt()

            graph.getOrPut(lightId) { mutableSetOf() }
            adjacentLights.split(",")
                .map(String::toInt)
                .forEach { neighbor ->
                    graph.getOrPut(lightId) { mutableSetOf() }.add(neighbor)
                    graph.getOrPut(neighbor) { mutableSetOf() }.add(lightId)
                }
        }

        return graph
    }

    private fun bfs(start: Int, wiringDefinition: WiringDefinition): Map<Int, Int> {
        val distances = mutableMapOf(start to 0)
        val queue = ArrayDeque<Int>()
        queue.add(start)

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()

            for (neighbor in wiringDefinition[current].orEmpty()) {
                if (neighbor !in distances) {
                    distances[neighbor] = distances[current]!! + 1
                    queue.add(neighbor)
                }
            }
        }

        return distances
    }
}
