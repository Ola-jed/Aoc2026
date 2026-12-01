object Utils {
    fun getInput(day: Int): String {
        return object {}.javaClass.getResourceAsStream("/day$day.txt")
            ?.bufferedReader()
            ?.use { it.readText() }
            ?: error("Input file day$day.txt not found in resources")
    }

    fun getInputAsLines(day: Int): List<String> {
        return getInput(day).split("\n").map { it.trim() }.filter { it.isNotBlank() }
    }

    fun getInputAsLinesNoTrim(day: Int): List<String> {
        return getInput(day).split("\n").filter { it.isNotBlank() }
    }
}