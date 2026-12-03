package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.collections.associateWithIndexed
import com.fwdekker.std.joinToString
import com.fwdekker.std.maths.histogram
import com.fwdekker.std.repeat


// See https://adventofcode.com/2026/day/2
class Day2(sample: Int? = null) : Day(year = 2026, day = 2, sample = sample) {
    private val stations = "roygbv"
    private val program = input.trim()
    private val distances =
        stations
            .toList()
            .associateWithIndexed { startIdx, _ ->
                val remaining = stations.repeat(2).drop(startIdx + 1)
                stations.associateWith { remaining.indexOf(it) + 1 }
            }

    private fun getRouteLength(route: String): Int =
        "r$route".windowed(size = 2).sumOf { distances[it[0]]!![it[1]]!! }


    override fun part1(): Int = getRouteLength(program)

    override fun part2(): Int {
        val hist = program.toList().histogram()
        return getRouteLength("rvbgyo".joinToString("") { it.repeat(hist[it] ?: 0) })
    }
}


fun main() = Day2().run()
