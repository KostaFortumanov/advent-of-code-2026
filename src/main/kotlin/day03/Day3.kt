package day03

import println
import readFileCharMatrix

private typealias Point = Pair<Int, Int>

fun main() {
    val input = readFileCharMatrix(3)

    part1(input).println()
    part2(input).println()
}

private fun part1(grid: List<List<Char>>): Int = countSquares(grid, allowRotation = false)

private fun part2(grid: List<List<Char>>): Int = countSquares(grid, allowRotation = true)

private fun countSquares(grid: List<List<Char>>, allowRotation: Boolean): Int {
    val points = grid.indices.flatMap { x ->
        grid[x].indices
            .filter { y -> grid[x][y] == '#' }
            .map { y -> x to y }
    }.toSet()

    return points.flatMap { p1 ->
        points.mapNotNull { p2 -> squareOnEdge(p1, p2, points, allowRotation) }
    }.toSet().size
}

private fun squareOnEdge(p1: Point, p2: Point, points: Set<Point>, allowRotation: Boolean): Set<Point>? {
    val [x1, y1] = p1
    val [x2, y2] = p2
    val dx = x2 - x1
    val dy = y2 - y1

    if (dx == 0 && dy == 0) return null
    if (!allowRotation && dx != 0 && dy != 0) return null

    val p3 = (x1 - dy) to (y1 + dx)
    val p4 = (x2 - dy) to (y2 + dx)

    return if (p3 in points && p4 in points) setOf(p1, p2, p3, p4) else null
}
