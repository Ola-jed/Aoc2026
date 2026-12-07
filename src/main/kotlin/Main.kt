import days.Day7

fun main() {
    val day = Day7()

    try {
        println(day.part1())
        println(day.part2())
    } catch ( e : Exception) {
        e.printStackTrace()
    }
}