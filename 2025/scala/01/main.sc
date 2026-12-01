//> using scala "3"

import java.nio.file.{Files, Path}
import scala.math.Fractional.Implicits.infixFractionalOps
import scala.math.Integral.Implicits.infixIntegralOps
import scala.math.Numeric.Implicits.infixNumericOps

def readInput(filename: String): Vector[String] =
    Files.readString(Path.of(filename)).linesIterator.toVector

def part1(lines: Vector[String]): Int = {
  var dial = 50
  var count = 0
  lines.foreach(f => {
    if f.startsWith("L") then{
      dial -= f.tail.toInt
      dial = dial % 100
    }else{
      dial += f.tail.toInt
      dial = dial % 100
    }
    if dial == 0 then count += 1
  })
  count
}


def part2(lines: Vector[String]): Int = {
  var dial = 50
  var count = 0

  lines.foreach { f =>
    val distance = f.tail.toInt
    val rest = distance % 100

    // Jede vollständige Umdrehung erreicht die Null einmal.
    count += distance / 100

    if f.startsWith("L") then {
      if dial != 0 && rest >= dial then count += 1
      dial = Math.floorMod(dial - rest, 100)
    } else {
      if dial + rest >= 100 then count += 1
      dial = Math.floorMod(dial + rest, 100)
    }
  }

  count
}
 

def solve(args: String*): Unit =
  val filename1 = args.headOption.getOrElse("input.txt")
  val input1 = readInput(filename1)

  println(s"Part 1: ${part1(input1)}")
  println(s"Part 2: ${part2(input1)}")


solve()