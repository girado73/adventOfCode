import java.io.File

fun main() {
    val lines = File("input.txt").readLines()

    val result1 = part1(lines)
    val result2 = part2(lines)

    println("Result 1: $result1")
    println("Result 1: $result2")
}

fun part1(lines: List<String>): Int {
    var dial = 50
    var count = 0
    lines.forEach {
        if(it.startsWith("L")){
            dial -= it.substring(1).toInt()
            dial %= 100
        }else{
            dial += it.substring(1).toInt()
            dial %= 100
        }
        if (dial == 0) count ++
    }
    return count
}

fun part2(lines: List<String>): Int {
    var dial = 50
    var count = 0
    lines.forEach {
        val distance = it.substring(1).toInt()
        val rest = distance % 100

        count += distance / 100

        if(it.startsWith("L")){
            if(dial != 0 && rest >= dial) count ++
            dial = Math.floorMod(dial - rest, 100)
        }else{
            if(dial + rest >= 100) count ++
            dial = Math.floorMod(dial + rest, 100)
        }
    }
    return count
}

main()