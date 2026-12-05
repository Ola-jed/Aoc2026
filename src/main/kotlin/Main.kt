import days.Day5

fun main() {
    val day = Day5()

    try {
        println(day.part1())
        println(day.part2())
    } catch ( e : Exception) {
        e.printStackTrace()
    }
}