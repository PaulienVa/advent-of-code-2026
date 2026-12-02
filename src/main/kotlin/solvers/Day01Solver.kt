package solvers

import java.util.SortedMap
import kotlin.collections.groupBy

class Day01Solver : Solver("Day01") {

    override fun part1(): Int {
        return lines.map { it.toInt() }.groupBy { it }.mapValues { it.value.size }.sortDescending().takeFirst(3).multiply()
    }

    override fun part2(): Int {
        return lines.map { it.toInt() }.groupBy { it }.mapValues { it.value.size }.sortAscending().takeFirst(3).multiply()
    }
}

private fun List<Int>.multiply(): Int {
    println(this)
    return this.reduce { acc, i -> acc * i }
}

private fun List<Pair<Int, Int>>.takeFirst(k: Int): List<Int> {
    println(this)
    return this.map { it.first }.take(k).toList()
}

private fun Map<Int, Int>.sortDescending(): List<Pair<Int, Int>> {
    return this.toList().sortedByDescending { it.second }
}

private fun Map<Int, Int>.sortAscending(): List<Pair<Int, Int>> {
    return this.toList().sortedBy { it.second }
}
