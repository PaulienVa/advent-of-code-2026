package solvers

import utils.readInput
import java.io.File

sealed class Solver(dayName: String) {
    val lines = readInput(dayName)

    abstract fun part1() : Int

    abstract fun part2(): Int
}