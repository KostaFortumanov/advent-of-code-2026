package day01

import println
import readFileLines

fun main() {
    val input = readFileLines(1).map { it.toInt() }

    part1(input).println()
    part2(input).println()
}

private fun part1(ids: List<Int>) = productOfFirstThree(ids, compareByDescending { it.value })

private fun part2(ids: List<Int>) = productOfFirstThree(ids, compareBy { it.value })

private fun productOfFirstThree(ids: List<Int>, order: Comparator<Map.Entry<Int, Int>>) = ids
    .groupingBy { it }.eachCount()
    .entries.sortedWith(order)
    .take(3)
    .fold(1) { acc, [id, _] -> acc * id }
