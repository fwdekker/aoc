package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.collections.asPair
import com.fwdekker.std.grid.Coords
import com.fwdekker.std.maths.minus
import com.fwdekker.std.maths.plus
import com.fwdekker.std.maths.vecDivide
import com.fwdekker.std.maths.vecTimes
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

    private val found = mutableMapOf<String, Pair<Int, Int>>()


    private fun find(label: String, history: Set<Instruction> = emptySet()): Pair<Int, Int>? {
        if (label in found) return found[label]

        return (instructions - history)
            .filter {
                it.label == label ||
                    (it is FromInstruction && it.anchor == label) ||
                    (it is BetweenInstruction && (it.anchor1 == label || it.anchor2 == label))
            }
            .mapNotNull { instr ->
                val newHistory = history + instr
                val find2 = { it: String -> find(it, newHistory) }

                when (instr) {
                    is AtInstruction -> instr.coords

                    is FromInstruction -> {
                        if (instr.label == label) find2(instr.anchor)?.plus(instr.diff)
                        else find2(instr.label)?.minus(instr.diff)
                    }

                    is BetweenInstruction -> {
                        when (label) {
                            instr.label -> {
                                val a1 = find2(instr.anchor1)
                                val a2 = find2(instr.anchor2)

                                if (a1 == null || a2 == null) null
                                else (a1 + a2).vecDivide(2)
                            }
                            instr.anchor1 -> {
                                val l = find2(instr.label)
                                val a2 = find2(instr.anchor2)

                                if (l == null || a2 == null) null
                                else (l.vecTimes(2) - a2)
                            }
                            else -> {
                                val l = find2(instr.label)
                                val a1 = find2(instr.anchor1)

                                if (l == null || a1 == null) null
                                else (l.vecTimes(2) - a1)
                            }
                        }
                    }

                    else -> error("Unknown instruction type.")
                }
            }
            .also { assert(it.size <= 1) }
            .singleOrNull()
            ?.also { found[label] = it }
    }


    override fun part1(): Pair<Int, Int> = find("SHOVEL")!!

    override fun part2(): Pair<Int, Int> {
        while (true) find("X")?.also { return it }
    }
}

abstract class Instruction {
    abstract val label: String
}

data class AtInstruction(override val label: String, val coords: Coords) : Instruction()

data class FromInstruction(override val label: String, val anchor: String, val diff: Coords) : Instruction()

data class BetweenInstruction(override val label: String, val anchor1: String, val anchor2: String) : Instruction()


fun main() = Day7().run()
