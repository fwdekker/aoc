package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.aoc.WalledChartGraph
import com.fwdekker.std.grid.Coords
import com.fwdekker.std.grid.allCoordsOf
import com.fwdekker.std.grid.get
import com.fwdekker.std.grid.toCharts
import com.fwdekker.std.maths.Graph
import com.fwdekker.std.maths.productOf


// See https://adventofcode.com/2026/day/10
class Day10(sample: Int? = null) : Day(year = 2026, day = 10, sample = sample) {
    private val charts = input.toCharts()


    override fun part1(): Long =
        charts.productOf { chart ->
            val graph = WalledChartGraph(chart)
            chart.allCoordsOf('@')
                .map { start ->
                    graph.distances(start)
                        .filterKeys { chart[it] == 'S' }
                        .filterValues { it != null }
                        .asSequence()
                        .map { start to it.key }
                }
                .combinations()
                .minOf { routes -> routes.sumOf { (start, end) -> graph.distance(start, end)!! } }
        }

    override fun part2(): Int = 0
}


fun main() = Day10().run()


fun findMinSumOf(
    graph: Graph<Coords>,
    startToEndDistances: Map<Coords, Map<Coords, Long?>>,
    visitedEnds: Set<Coords>
): Long? {
    val (start, ends) = startToEndDistances.toList().firstOrNull() ?: return null

    return ends
        .filterKeys { it !in visitedEnds }
        .filterValues { it != null }
        .mapNotNull { (end, distance) ->
            val remainder =
                if (startToEndDistances.size == 1) 0L
                else findMinSumOf(graph, startToEndDistances - start, visitedEnds + end)

            if (distance == null || remainder == null) null
            else distance + remainder
        }
        .minOrNull()
}


fun <T> Sequence<Sequence<T>>.combinations(): Sequence<Set<T>> {
    fun inner(options: Sequence<Sequence<T>>, chosen: Set<T>): Sequence<Set<T>> =
        options.firstOrNull()
            ?.minus(chosen)
            ?.flatMap { element -> inner(options.drop(1), chosen + element).map { it + element } }
            ?: emptySequence()

    return inner(this, emptySet())
}
