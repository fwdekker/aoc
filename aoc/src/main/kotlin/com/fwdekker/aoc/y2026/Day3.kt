package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.collections.indicesOf
import com.fwdekker.std.grid.Grid
import com.fwdekker.std.grid.allCoordsOf
import com.fwdekker.std.grid.col
import com.fwdekker.std.grid.row
import com.fwdekker.std.grid.toChart
import com.fwdekker.std.maths.combinations
import com.fwdekker.std.maths.minus
import com.fwdekker.std.maths.plus


// See https://adventofcode.com/2026/day/3
class Day3(sample: Int? = null) : Day(year = 2026, day = 3, sample = sample) {
    private val map: Grid<Char> = input.toChart()
    private val trees = map.allCoordsOf('#').toSet()


    override fun part1(): Int =
        trees.sumOf { (row1, col1) ->
            map.row(row1)
                .indicesOf(drop = col1 + 1) { it == '#' }
                .count { col2 ->
                    val row2 = row1 + (col2 - col1)
                    (row2 to col1) in trees && (row2 to col2) in trees
                }
        }

    override fun part2(): Int =
        trees
            .combinations(2)
            .filter { (tree1, tree2) ->
                tree2.row >= tree1.row && tree2.col > tree1.col
            }
            .count { (tree1, tree2) ->
                val step = (tree2 - tree1).let { -it.col to it.row }
                tree2 + step in trees && tree1 + step in trees
            }
}


fun main() = Day3().run()
