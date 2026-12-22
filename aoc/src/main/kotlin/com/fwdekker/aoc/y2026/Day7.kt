package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.collections.asPair
import com.fwdekker.std.foldUntilEquilibrium
import com.fwdekker.std.grid.Coords
import com.fwdekker.std.grid.col
import com.fwdekker.std.grid.row
import com.fwdekker.std.maths.RowSpec
import com.fwdekker.std.maths.linearSolve
import com.fwdekker.std.maths.toInts
import com.fwdekker.std.toInts


// See https://adventofcode.com/2026/day/7
class Day7(sample: Int? = null) : Day(year = 2026, day = 7, sample = sample) {
    private val instructions: Set<Instruction> = input.lines()
        .map { line ->
            val label = line.takeWhile { it != ' ' }
            if (" is between " in line) {
                line.substringAfter(" is between ").split(" and ")
                    .let { BetweenInstruction(label, it[0], it[1]) }
            } else if (" is at " in line) {
                line.substringAfter(" is at ").toInts(',').asPair()
                    .let { AtInstruction(label, it) }
            } else {
                line.substringAfter(" is ").split(" from ")
                    .let { (diff, loc) -> FromInstruction(label, loc, diff.toInts(',').asPair()) }
            }
        }
        .toSet()

    private fun prune(label: String): Set<String> =
        setOf(label).foldUntilEquilibrium { label -> instructions.filter { label in it.labels }.flatMap { it.labels } }

    private fun find(label: String): Pair<Int, Int> {
        val labels = prune(label)
        val equations =
            instructions
                .filter { instr -> instr.labels.any { it in labels } }
                .flatMap { listOf(it.rowEquation, it.colEquation) }
        return linearSolve(equations).let { it["$label-row"]!! to it["$label-col"]!! }.toInts()
    }


    override fun part1(): Pair<Int, Int> = find("SHOVEL")

    override fun part2(): Pair<Int, Int> = find("X")


    private abstract class Instruction {
        abstract val labels: Set<String>
        abstract val rowEquation: RowSpec<Float>
        abstract val colEquation: RowSpec<Float>
    }

    private class AtInstruction(label: String, coords: Coords) : Instruction() {
        override val labels = setOf(label)
        override val rowEquation = mapOf("$label-row" to 1f) to coords.row.toFloat()
        override val colEquation = mapOf("$label-col" to 1f) to coords.col.toFloat()
    }

    private class FromInstruction(label: String, anchor: String, diff: Coords) : Instruction() {
        override val labels = setOf(label, anchor)
        override val rowEquation = mapOf("$label-row" to 1f, "$anchor-row" to -1f) to diff.row.toFloat()
        override val colEquation = mapOf("$label-col" to 1f, "$anchor-col" to -1f) to diff.col.toFloat()
    }

    private class BetweenInstruction(label: String, anchor1: String, anchor2: String) : Instruction() {
        override val labels = setOf(label, anchor1, anchor2)
        override val rowEquation = mapOf("$label-row" to 2f, "$anchor1-row" to -1f, "$anchor2-row" to -1f) to 0f
        override val colEquation = mapOf("$label-col" to 2f, "$anchor1-col" to -1f, "$anchor2-col" to -1f) to 0f
    }
}


fun main() = Day7().run()
