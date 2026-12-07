package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.collections.firsts
import com.fwdekker.std.collections.seconds
import com.fwdekker.std.collections.swap
import com.fwdekker.std.grid.coordsOf
import com.fwdekker.std.grid.flipLR
import com.fwdekker.std.grid.flipUD
import com.fwdekker.std.grid.rotateCW
import com.fwdekker.std.linesNotBlank
import com.fwdekker.std.maths.floorSqrt
import com.fwdekker.std.maths.minus
import com.fwdekker.std.maths.plus
import com.fwdekker.std.toInts


// See https://adventofcode.com/2026/day/6
class Day6(sample: Int? = null) : Day(year = 2026, day = 6, sample = sample) {
    private val wires =
        input.linesNotBlank()
            .map { it.split('-') }
            .map { it[0].toInt() to it[1].toInts(',') }
            .flatMap { (from, tos) -> tos.map { from to it } }
    private val edges = (wires + wires.map { it.swap() }).toSet()
    private val nodes = edges.firsts().toSet()

    private fun reconstructGrid(): List<List<Int>> {
        val height = floorSqrt(nodes.size)
        val grid = MutableList(height) { MutableList<Int?>(height) { null } }

        val todo = nodes.toMutableSet()
        val placed = mutableSetOf<Int>()

        val neighbours = edges.groupBy { it.first }.mapValues { it.value.seconds() }
        val corners = neighbours.filter { it.value.size == 2 }.keys.toList()
        assert(corners.size == 4)
        val edges = neighbours.filter { it.value.size == 3 }.keys

        // Fill in first line
        grid[0][0] = corners[0]
            .also { todo -= it; placed += it }
        grid[0][1] = neighbours[corners[0]]!![0]
            .also { todo -= it; placed += it }

        (2..<height).forEach { i ->
            grid[0][i] =
                neighbours[grid[0][i - 1]]!!
                    .single { (it in edges || it in corners) && it !in placed }
                    .also { todo -= it; placed += it }
        }

        // Next lines
        (1..<height).forEach { row ->
            grid[row][0] = (edges + corners)
                .single { it in todo && grid[row - 1][0]!! in neighbours[it]!! }
                .also { todo -= it; placed += it }

            (1..<height).forEach { col ->
                grid[row][col] = todo
                    .single {
                        val n = neighbours[it]!!
                        grid[row - 1][col] in n && grid[row][col - 1] in n
                    }
                    .also { todo -= it; placed += it }
            }
        }

        return grid.map { row -> row.map { it!! } }
    }


    override fun part1(): Int {
        val grid = reconstructGrid()
        return grid[grid.size / 2][grid.size / 2]
    }

    override fun part2(): String {
        val delta = (47 to 30) - (29 to 59)

        var grid = reconstructGrid()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.flipLR()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.flipUD()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()
        if (grid.coordsOf(1) - grid.coordsOf(2) != delta)
            grid = grid.rotateCW()

        val translation = (47 to 30) - grid.coordsOf(1)

        assert(grid.coordsOf(1) - grid.coordsOf(2) == delta)
        return grid
            .map { it.indexOf(2026) }
            .withIndex()
            .single { it.value != -1 }
            .let { it.index to it.value }
            .let { it + translation }
            .let { "${it.first},${it.second}" }
    }
}


fun main() = Day6().run()
