package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.maths.histogram
import com.fwdekker.std.maths.productOf
import com.fwdekker.std.toLongs


// See https://adventofcode.com/2026/day/1
class Day1(sample: Int? = null) : Day(year = 2026, day = 1, sample = sample) {
    private val ids = input.toLongs('\n')


    override fun part1(): Long =
        ids.histogram().toList().sortedByDescending { it.second }.take(3).productOf { it.first }

    override fun part2(): Long =
        ids.histogram().toList().sortedBy { it.second }.take(3).productOf { it.first }
}


fun main() = Day1().run()
