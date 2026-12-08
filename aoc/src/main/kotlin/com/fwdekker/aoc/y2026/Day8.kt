package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.collections.asTriple
import com.fwdekker.std.linesNotBlank
import com.fwdekker.std.maths.naturalNumbersInt
import com.fwdekker.std.maths.toIntExact
import com.fwdekker.std.runningFoldSelf
import com.fwdekker.std.takeAfter
import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode
import kotlin.math.max


// See https://adventofcode.com/2026/day/8
class Day8(sample: Int? = null) : Day(year = 2026, day = 8, sample = sample) {
    private val situation = input.linesNotBlank().map { it.takeAfter(": ") }.asTriple()
    private val seed = situation.first
    private val start = situation.second.toInt()
    private val lateStart = start.toLong() + 100_000_000_000_000L
    private val length = situation.third.toInt()

    /**
     * Password length after [step]s.
     */
    private fun lengthAfterStep(step: Long): Long = seed.length + step * (step + 1) / 2

    /**
     * Required number of steps to achieve password [length].
     */
    private fun stepsForLength(length: Long): Long =
        if (length <= seed.length) {
            0L
        } else {
            ((8L * (length - seed.length)).toBigDecimal().inc().sqrt(MathContext.DECIMAL128).dec() / BigDecimal.TWO)
                .setScale(0, RoundingMode.UP)
                .toLong()
        }

    /**
     * Returns the index of the character on which the given [index] is based.
     */
    private fun findPreviousIndex(index: Long): Long {
        if (index < seed.length) return index

        val step = stepsForLength(index + 1)
        val indexInStep = index - lengthAfterStep(step - 1)
        return step + step - indexInStep - 2
    }

    /**
     * Returns the index in the starting [seed] on which the given [index] is based.
     */
    private fun findOriginalIndex(index: Long): Int =
        index.runningFoldSelf { findPreviousIndex(it) }.dropWhile { it >= seed.length }.first().toIntExact()


    override fun part1(): String =
        naturalNumbersInt(start = 1)
            .runningFold(seed) { acc, step -> acc + acc.drop(step - 1).take(step).reversed() }
            .dropWhile { it.length < start + length }
            .first()
            .drop(max(0, start - 1))
            .take(length)

    override fun part2(): String =
        (lateStart - 1L..<lateStart + length - 1L)
            .map { seed[findOriginalIndex(it)] }
            .joinToString("")
}


fun main() = Day8().run()
