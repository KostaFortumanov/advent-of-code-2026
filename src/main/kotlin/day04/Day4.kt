package day04

import println
import readFileLines

fun main() {
    val input = readFileLines(4)

    part1(input).println()
    part2(input).println()
}

private fun part1(barcodes: List<String>): Int =
    barcodes.sumOf(::printCost)

private fun part2(barcodes: List<String>): Int =
    printCost(barcodes.joinToString(""))

private fun printCost(barcode: String): Int =
    (1..barcode.length).first { patternSize ->
        barcode.withIndex()
            .filter { it.value != '?' }
            .groupBy({ it.index % patternSize }, { it.value })
            .values.all { it.distinct().size == 1 }
    }
