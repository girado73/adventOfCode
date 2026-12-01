//> using scala "3"

import java.nio.file.{Files, Path}
import scala.math.Fractional.Implicits.infixFractionalOps
import scala.math.Integral.Implicits.infixIntegralOps
import scala.math.Numeric.Implicits.infixNumericOps

  def readInput(filename: String): Vector[String] =
    Files.readString(Path.of(filename)).linesIterator.toVector

  def part1(lines: Vector[String]): Int = {
    val numbers = lines.map(_.toInt)
    val frequencyMap = numbers.groupBy(identity).view.mapValues(_.size)
    val top3 = frequencyMap.toSeq.sortBy(-_._2).take(3).map(_._1)
    top3.product
  }


def part2(lines: Vector[String]): Int = {
  lines.map(_.toInt).groupBy(identity).view.mapValues(_.size).toSeq.sortBy(_._2).take(3).map(_._1).product
}
 

  @main def solve(args: String*): Unit =
  val filename1 = args.headOption.getOrElse("input.txt")
  val input1 = readInput(filename1)

  println(s"Part 1: ${part1(input1)}")
  println(s"Part 2: ${part2(input1)}")



