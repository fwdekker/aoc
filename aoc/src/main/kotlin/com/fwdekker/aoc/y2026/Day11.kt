package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.linesNotBlank
import com.fwdekker.std.maths.filterGeq
import com.fwdekker.std.maths.filterGr
import com.fwdekker.std.maths.filterLe
import com.fwdekker.std.maths.filterLeq
import com.fwdekker.std.maths.scale
import com.fwdekker.std.maths.shift
import com.fwdekker.std.maths.simplify
import com.fwdekker.std.maths.size
import com.fwdekker.std.takeAfter


// See https://adventofcode.com/2026/day/11
class Day11(sample: Int? = null) : Day(year = 2026, day = 11, sample = sample) {
    private typealias Instruction = Pair<(Long) -> Long, (LongRange) -> List<LongRange>>

    private fun Instruction.run(acc: Long): Long = first(acc)
    private fun Instruction.reverse(acc: LongRange): List<LongRange> = second(acc)

    private val instructions: List<Instruction> =
        input.linesNotBlank().map { line ->
            val instruction =
                if ("acc + " in line) {
                    val operand = line.takeAfter("acc + ").takeWhile { it != ' ' }.toLong()
                    Instruction({ it + operand }, { listOf(it.shift(-operand)) })
                } else {
                    val operand = line.takeAfter("acc = ").takeWhile { it != ' ' }.toLong()
                    Instruction({ operand - it }, { listOf(it.scale(-1).shift(operand)) })
                }

            if ("if acc" !in line) {
                instruction
            } else if (" > " in line) {
                val operand = line.takeAfter(" > ").toLong()
                Instruction(
                    { if (it > operand) instruction.run(it) else it },
                    { acc -> listOf(acc.filterLeq(operand)) + instruction.reverse(acc).map { it.filterGr(operand) } },
                )
            } else {
                val operand = line.takeAfter(" < ").toLong()
                Instruction(
                    { if (it < operand) instruction.run(it) else it },
                    { acc -> listOf(acc.filterGeq(operand)) + instruction.reverse(acc).map { it.filterLe(operand) } },
                )
            }
        }


    override fun part1(): Long =
        instructions.fold(2026L) { acc, instruction -> instruction.first(acc) }

    override fun part2(): Long =
        instructions.reversed()
            .fold(listOf(2026L..2026L)) { acc, instruction -> acc.flatMap { instruction.reverse(it) }.simplify() }
            .sumOf { it.size() }
}


fun main() = Day11().run()
