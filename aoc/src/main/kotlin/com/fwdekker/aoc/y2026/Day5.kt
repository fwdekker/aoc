package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.std.foldUntilEquilibrium
import com.fwdekker.std.maths.join
import com.fwdekker.std.maths.multichoose


// See https://adventofcode.com/2026/day/5
class Day5(sample: Int? = null) : Day(year = 2026, day = 5, sample = sample) {
    private val buttons = input.split(' ').map { it.removeSurrounding("[", "]") }


    override fun part1(): Long =
        buttons
            .multichoose(minSize = 1, maxSize = 3)
            .map { it.fold(0L) { display, button -> pushButton(display, button) } }
            .distinct()
            .sum()

    override fun part2(): Long =
        setOf(0L)
            .foldUntilEquilibrium { display ->
                buttons.map { button ->
                    val newDisplay = pushButton(display, button)
                    if (newDisplay >= 10_000) display else newDisplay
                }
            }
            .sum()


    private fun pushButton(display: Long, button: String): Long =
        if (button == "bksp") display / 10
        else if (button == "oct") display.toString(8).toLong()
        else if (button[0] == '*') button.drop(1).toLong() * display
        else if (button[0] == '/') button.drop(1).toLong().let { if (it == 0L) 0L else display / it }
        else if ('>' in button) button.split("->").let { (from, to) -> display.toString().replace(from, to).toLong() }
        else display.join(button.toLong())
}


fun main() = Day5().run()
