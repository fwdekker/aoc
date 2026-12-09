package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.collections.neverNull
import com.fwdekker.std.grid.Cardinal
import com.fwdekker.std.grid.East
import com.fwdekker.std.grid.North
import com.fwdekker.std.grid.South
import com.fwdekker.std.grid.West
import com.fwdekker.std.grid.allCoordsOf
import com.fwdekker.std.grid.get
import com.fwdekker.std.grid.getOrNull
import com.fwdekker.std.grid.move
import com.fwdekker.std.grid.mutable
import com.fwdekker.std.grid.set
import com.fwdekker.std.grid.toChart
import com.fwdekker.std.maths.sum


// See https://adventofcode.com/2026/day/9
class Day9(sample: Int? = null) : Day(year = 2026, day = 9, sample = sample) {
    private val mainboard = input.toChart().mutable()
    private val weights = mapOf('|' to 2L, '-' to 3L, 'F' to 5L, '7' to 7L, 'L' to 11L, 'J' to 13L).neverNull()
    private val connects = mapOf(
        North to setOf('|', 'L', 'J'),
        East to setOf('-', 'F', 'L'),
        South to setOf('|', 'F', '7'),
        West to setOf('-', '7', 'J'),
    ).neverNull()


    override fun part1(): Long {
        do {
            var changed = 0
            for (coords in mainboard.allCoordsOf('.')) {
                val neighbours = Cardinal.entries.associateWith { mainboard.getOrNull(coords.move(it)) }
                val blocked = neighbours.mapValues { (dir, it) -> it !in connects[dir.behind] + '.' }
                val requirements =
                    if (blocked.values.sum() == 2) blocked.mapValues { (_, it) -> !it }.neverNull()
                    else neighbours.mapValues { (dir, it) -> it in connects[dir.behind] }.neverNull()

                if (requirements.values.sum() != 2)
                    continue

                mainboard[coords] = when {
                    requirements[North] && requirements[East] -> 'L'
                    requirements[North] && requirements[West] -> 'J'
                    requirements[North] && requirements[South] -> '|'
                    requirements[East] && requirements[West] -> '-'
                    requirements[East] && requirements[South] -> 'F'
                    requirements[South] && requirements[West] -> '7'
                    else -> error("Impossible branch.")
                }
                changed++
            }
        } while (changed > 0)

        return mainboard
            .allCoordsOf { it != '.' && it != '#' }
            .sumOf { coords -> weights[mainboard[coords]] * (1L + coords.first + (coords.second * 1_000L)) }
    }

    override fun part2(): Int = 0
}


fun main() = Day9().run()
