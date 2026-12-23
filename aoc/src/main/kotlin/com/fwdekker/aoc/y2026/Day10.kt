package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.aoc.WalledChartGraph
import com.fwdekker.std.grid.Cardinal
import com.fwdekker.std.grid.Chart
import com.fwdekker.std.grid.Coords
import com.fwdekker.std.grid.allCoordsOf
import com.fwdekker.std.grid.contains
import com.fwdekker.std.grid.get
import com.fwdekker.std.grid.move
import com.fwdekker.std.grid.toCharts
import com.fwdekker.std.maths.Graph
import com.fwdekker.std.maths.productOf


// See https://adventofcode.com/2026/day/10
class Day10(sample: Int? = null) : Day(year = 2026, day = 10, sample = sample) {
    private val charts = input.toCharts()


    override fun part1(): Long =
        charts
            .map { Triple(WalledChartGraph(it), it.allCoordsOf('@'), it.allCoordsOf('S')) }
            .productOf { (graph, starts, ends) -> starts.zip(ends).sumOf { graph.distance(it.first, it.second)!! } }

    override fun part2(): Long = charts.productOf { MultiRobotGraph(it).multiDistance() }
}

class MultiRobotGraph(private val chart: Chart) : Graph<List<Coords>>() {
    private val simpleGraph = WalledChartGraph(chart)
    private val starts = chart.allCoordsOf('@').toList()
    private val ends = chart.allCoordsOf('S').toList()

    init {
        ends.forEach { simpleGraph.distances(it) }
    }

    override val nodes: Collection<List<Coords>> by lazy { error("Too expensive.") }

    override fun getNeighbours(node: List<Coords>): Collection<List<Coords>> =
        Cardinal.entries.map { direction ->
            node.map { robot ->
                val maybe = robot.move(direction)
                if (maybe in chart && chart[maybe] != '#') maybe
                else robot
            }
        }

    override fun getWeight(start: List<Coords>, end: List<Coords>): Long = 1L

    override fun approxDist(start: List<Coords>, node: List<Coords>): Long =
        node.mapIndexed { idx, n -> simpleGraph.distance(ends[idx], n)!! }.max()

    fun multiDistance(): Long = distance(starts, ends)!!
}


fun main() = Day10().run()
