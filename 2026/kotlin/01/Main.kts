import java.io.File

fun main() {
    val lines = File("input.txt").readLines()

    val result1 = part1(lines)
    val result2 = part2(lines)

    println("Result 1: $result1")
    println("Result 1: $result2")
}

fun part1(lines: List<String>): Int {
    val numbers = lines.mapNotNull { it.toIntOrNull() }
    val frequencyMap = numbers.groupingBy { it }.eachCount()
    return frequencyMap.entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }
        .reduce { acc, num -> acc * num }
}

fun part2(lines: List<String>): Int {
    return lines
        .mapNotNull { it.toIntOrNull() }
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedBy { it.value }
        .take(3)
        .map { it.key }
        .reduce { acc, num -> acc * num }
}

main()