package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.collections.mapLast
import com.fwdekker.std.linesNotBlank


// See https://adventofcode.com/2026/day/4
class Day4(sample: Int? = null) : Day(year = 2026, day = 4, sample = sample) {
    private val barcodes = input.linesNotBlank()

    private fun getInstructionLength(barcode: String): Int =
        (1..barcode.length).first { length ->
            barcode
                .chunked(length)
                .mapLast { it.padEnd(length, '?') }
                .fold("?".repeat(length)) { acc, chunk ->
                    acc.zip(chunk)
                        .map { (a, b) ->
                            if (a == '?') b
                            else if (b == '?') a
                            else if (a == b) a
                            else '!'
                        }
                        .joinToString("")
                }
                .none { it == '!' }
        }


    override fun part1(): Int = barcodes.sumOf { getInstructionLength(it) }

    override fun part2(): Int = getInstructionLength(barcodes.joinToString(""))
}


fun main() = Day4().run()
