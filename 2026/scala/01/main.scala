//> using scala "3"

import java.nio.file.{Files, Path}

def readInput(filename: String): Vector[String] =
  Files.readString(Path.of(filename)).linesIterator.toVector

def part1(lines: Vector[String]): Int =
  // Beispiel: Anzahl der Zeilen
  lines.size

def part2(lines: Vector[String]): Int =
  // Beispiel: Gesamtzahl der Zeichen ohne Zeilenumbrüche
  lines.map(_.length).sum

@main def solve(args: String*): Unit =
  val filename = args.headOption.getOrElse("input.txt")
  val input = readInput(filename)

  println(s"Part 1: ${part1(input)}")
  println(s"Part 2: ${part2(input)}")

