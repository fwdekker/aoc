package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.aoc.WalledChartGraph
import com.fwdekker.std.grid.allCoordsOf
import com.fwdekker.std.grid.toCharts
import com.fwdekker.std.maths.productOf


// See https://adventofcode.com/2026/day/10
class Day10(sample: Int? = null) : Day(year = 2026, day = 10, sample = sample) {
    private val charts = input.toCharts()


    override fun part1(): Long =
        charts.productOf { chart ->
            val graph = WalledChartGraph(chart)
            val starts = chart.allCoordsOf('@').toSet()
            val ends = chart.allCoordsOf('S').toSet()

            starts.forEach { graph.distances(it) }
            combinations(starts, ends, { a, b -> graph.distance(a, b) != null })
                .map { routes -> routes.mapNotNull { graph.distance(it.first, it.second) } }
                .filter { it.size == starts.size }
                .minOf { it.sum() }
        }

    override fun part2(): Int = 0
}

private fun <T> combinations(
    starts: Set<T>,
    ends: Set<T>,
    isReachable: (T, T) -> Boolean,
    chosen: List<Pair<T, T>> = emptyList(),
): Sequence<List<Pair<T, T>>> {
    if (starts.isEmpty()) return sequenceOf(chosen)

    val start = starts.first()
    return ends.asSequence()
        .filter { isReachable(start, it) }
        .flatMap { end -> combinations(starts.minus(start), ends.minus(end), isReachable, chosen + (start to end)) }
}


fun main() = Day10().run()
