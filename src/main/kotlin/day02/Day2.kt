package day02

import println
import readFileLines

private val pattern = "roygbv".mapIndexed { index, ch -> ch to index }.toMap()

fun main() {
    val input = readFileLines(2).first()

    part1(input).println()
    part2(input).println()
}

private fun part1(program: String): Int = calculateDistance(program)

private fun part2(program: String): Int = calculateDistance(optimizeProgram(program))

private fun optimizeProgram(program: String): String {
    val programCount = program.groupingBy { it }.eachCount()
    return generateSequence(State().position to programCount) { [position, remaining] ->
        remaining.keys
            .maxByOrNull { calculateDistance(position, it) }
            ?.let { next -> next to remaining.decrement(next) }
    }.drop(1).joinToString("") { [waypoint, _] ->
        waypoint.toString()
    }
}

private fun Map<Char, Int>.decrement(key: Char): Map<Char, Int> =
    if (getValue(key) > 1) this + (key to getValue(key) - 1) else this - key

private fun calculateDistance(program: String): Int =
    program.fold(State()) { (position, distance), waypoint ->
        State(waypoint, distance + calculateDistance(position, waypoint))
    }.distance

private fun calculateDistance(fromWaypoint: Char, toWaypoint: Char): Int {
    val fromIndex = pattern[fromWaypoint]
        ?: throw IllegalArgumentException("Invalid waypoint $fromWaypoint")
    val toIndex = pattern[toWaypoint]
        ?: throw IllegalArgumentException("Invalid waypoint $toWaypoint")

    return if (toIndex <= fromIndex) {
        pattern.size - (fromIndex - toIndex)
    } else {
        toIndex - fromIndex
    }
}

private data class State(val position: Char = 'r', val distance: Int = 0)
