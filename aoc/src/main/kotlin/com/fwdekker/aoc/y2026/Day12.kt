package com.fwdekker.aoc.y2026

import com.fwdekker.aoc.Day
import com.fwdekker.aoc.WalledChartGraph
import com.fwdekker.std.collections.neverNullMapOf
import com.fwdekker.std.grid.Cardinal
import com.fwdekker.std.grid.Chart
import com.fwdekker.std.grid.Coords
import com.fwdekker.std.grid.East
import com.fwdekker.std.grid.Heading
import com.fwdekker.std.grid.North
import com.fwdekker.std.grid.South
import com.fwdekker.std.grid.West
import com.fwdekker.std.grid.allCoords
import com.fwdekker.std.grid.contains
import com.fwdekker.std.grid.get
import com.fwdekker.std.grid.lastColIndex
import com.fwdekker.std.grid.lastRowIndex
import com.fwdekker.std.grid.toChart
import com.fwdekker.std.maths.Graph
import com.fwdekker.std.maths.cartesian
import com.fwdekker.std.maths.combinations


// See https://adventofcode.com/2026/day/12
class Day12(sample: Int? = null) : Day(year = 2026, day = 12, sample = sample) {
    private val rooms =
        input
            .split("\n\n\n")
            .map { it.split("\n\n") }
            .map { Room(it[0].removeSurrounding("Room \"", "\":").single(), it[1].toChart(), it[2].toChart()) }
            .associateBy { it.name }

    private val mundaneDistances =
        rooms.values
            .flatMap { room ->
                val graph = WalledChartGraph(room.mundane)
                Cardinal.entries.combinations(2)
                    .map { (start, end) ->
                        (room to (start to end)) to graph.distance(room.exits[start], room.exits[end])
                    }
            }
            .toMap()

    private val recursiveGraphs =
        rooms.values.associateWith { room -> RecursiveGraph(room.recursive) }

    private val recursiveDistances =
        mutableMapOf<Pair<Pair<Room, Int>, Pair<Heading, Heading>>, Long?>()


    private fun getDistance(room: Room, start: Heading, end: Heading, depth: Int): Long? =
        if (depth < 0) {
            mundaneDistances[room to (start.direction as Cardinal to end.direction as Cardinal)]
        } else {
            recursiveDistances.getOrPut((room to depth) to (start to end)) {
                recursiveGraphs[room]!!.shortestPath(start, end)
                    ?.windowed(2)
                    ?.sumOf { (start, end) ->
                        if (start.coords != end.coords) {
                            require(end.direction.behind == start.direction)
                            1L
                        } else {
                            require(end.direction != start.direction)
                            getDistance0(
                                rooms[room.recursive[start.coords]]!!,
                                start.direction as Cardinal,
                                end.direction as Cardinal,
                                depth - 1,
                            ) ?: Long.MAX_VALUE
                        }
                    }
            }
        }

    private fun getDistance0(room: Room, start: Cardinal, end: Cardinal, depth: Int): Long? =
        getDistance(
            room,
            start.let { Heading(room.exits[it], it) },
            end.let { Heading(room.exits[it], it) },
            depth,
        )


    override fun part1(): Long? = getDistance0(rooms['T']!!, West, East, depth = 8)

    override fun part2(): Int = 0


    private data class Room(val name: Char, val recursive: Chart, val mundane: Chart) {
        val exits = neverNullMapOf(
            North to Coords(0, recursive.lastColIndex / 2),
            East to Coords(recursive.lastRowIndex / 2, recursive.lastColIndex),
            South to Coords(recursive.lastRowIndex, recursive.lastColIndex / 2),
            West to Coords(recursive.lastRowIndex / 2, 0),
        )
    }

    /**
     * Room graph with SINGLE level of recursion. Contains one node for each exit in each sub-room.
     */
    private inner class RecursiveGraph(private val chart: Chart) : Graph<Heading>() {
        override val nodes: Collection<Heading> =
            chart.allCoords
                .filter { chart[it] != '#' }
                .cartesian(Cardinal.entries)
                .map { Heading(it.first, it.second) }
                .toList()

        override fun getNeighbours(node: Heading): Collection<Heading> =
            listOf(
                node.face { left },
                node.face { behind },
                node.face { right },
                node.go { ahead }.face { behind },
            ).filter { it.coords in chart }

        override fun getWeight(start: Heading, end: Heading): Long =
            if (start.coords != end.coords) {
                require(end.direction.behind == start.direction)
                1L
            } else {
                require(end.direction != start.direction)
                val room = rooms[chart[start.coords]]
                val start = start.direction as Cardinal
                val end = end.direction as Cardinal

                mundaneDistances[room to (start to end)] ?: Long.MAX_VALUE
            }
    }
}


fun main() = Day12().run()
