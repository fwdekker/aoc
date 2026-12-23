@file:Suppress("unused")

package com.fwdekker.std.maths

import com.fwdekker.std.collections.associate
import com.fwdekker.std.collections.foldSum
import java.util.ArrayDeque
import java.util.Deque
import java.util.PriorityQueue


/**
 * A graph.
 */
abstract class Graph<N : Any> {
    /**
     * The collection of all nodes in the graph.
     */
    abstract val nodes: Collection<N>

    /**
     * Returns the collection of all neighbours of the given [node].
     */
    abstract fun getNeighbours(node: N): Collection<N>

    /**
     * Returns the (strictly positive) weight of the edge from [start] to [end].
     *
     * If this returns [Long.MAX_VALUE], then pathfinding will pretend this edge does not exist.
     */
    abstract fun getWeight(start: N, end: N): Long

    /**
     * Returns a lower bound on the distance between [start] and [node]. Used to prioritize during [dijkstra].
     */
    open fun approxDist(start: N, node: N): Long? = null


    private val cachedDistances = mutableMapOf<N, MutableMap<N, Long?>>()
    private val cachedShortestPaths = mutableMapOf<N, MutableMap<N, List<N>?>>()


    /**
     * Traverses all nodes in breadth-first order.
     */
    fun breadthFirst(start: N): Sequence<N> = dequeTraversal(start, Deque<N>::removeFirst)

    /**
     * Traverses all nodes in depth-first order.
     */
    fun depthFirst(start: N): Sequence<N> = dequeTraversal(start, Deque<N>::removeLast)

    private fun dequeTraversal(start: N, next: Deque<N>.() -> N): Sequence<N> =
        sequence {
            val seen = mutableSetOf<N>()
            val queue = ArrayDeque<N>()

            queue += start
            while (queue.isNotEmpty()) {
                val node = next(queue)
                yield(node)

                seen += node
                queue += getNeighbours(node).filter { it !in seen }
            }
        }


    /**
     * Returns the length of the shortest path from [start] to [end], or `null` if there is no such path.
     */
    fun distance(start: N, end: N): Long? {
        val known = cachedDistances.getOrPut(start) { mutableMapOf() }
        if (end !in known)
            known.putAll(dijkstra(start, end).distances)
        return known[end]
    }

    /**
     * Returns the [distance] from [start] to each of the [nodes].
     */
    fun distances(start: N): Map<N, Long?> {
        val known = cachedDistances.getOrPut(start) { mutableMapOf() }
        val missing = nodes.asSequence().filter { it !in known }.take(2).toList()
        if (missing.isNotEmpty())
            known.putAll(dijkstra(start, missing.singleOrNull()).distances)
        return known
    }

    /**
     * Returns the [distance] between each pair of [nodes].
     */
    fun distances(): Map<Pair<N, N>, Long?> =
        nodes.map { start -> distances(start).associate { (start to it.key) to it.value } }.foldSum()

    /**
     * Returns the shortest path from [start] to [end], or `null` if there is no such path.
     */
    fun shortestPath(start: N, end: N): List<N>? {
        val knownDistances = cachedDistances.getOrPut(start) { mutableMapOf() }
        val knownPaths = cachedShortestPaths.getOrPut(start) { mutableMapOf() }
        if (end !in knownPaths) {
            val discovered = dijkstra(start, end)
            knownDistances.putAll(discovered.distances)
            knownPaths.putAll(discovered.paths())
        }
        return knownPaths[end]
    }

    /**
     * Returns the [shortestPath] from [start] to each of the [nodes].
     */
    fun shortestPaths(start: N): Map<N, List<N>?> {
        val knownDistances = cachedDistances.getOrPut(start) { mutableMapOf() }
        val knownPaths = cachedShortestPaths.getOrPut(start) { mutableMapOf() }
        val missing = nodes.asSequence().filter { it !in knownPaths }.take(2).toList()
        if (missing.isNotEmpty()) {
            val discovered = dijkstra(start, missing.singleOrNull())
            knownDistances.putAll(discovered.distances)
            knownPaths.putAll(discovered.paths())
        }
        return knownPaths
    }

    /**
     * Returns the [shortestPath] between each pair of [nodes].
     */
    fun shortestPaths(): Map<Pair<N, N>, List<N>?> =
        nodes.map { start -> shortestPaths(start).associate { (start to it.key) to it.value } }.foldSum()


    private data class DijkstraResult<N>(val distances: Map<N, Long>, private val pathsFun: () -> Map<N, List<N>>) {
        fun paths(): Map<N, List<N>> = pathsFun()
    }

    /**
     * Runs Dijkstra's algorithm on the graph, starting at [start].
     *
     * The returned value has two parts: a map from each node to its distance from [start], and a map from each node to
     * the found shortest path.
     *
     * If [end] is given, the algorithm terminates once the shortest path to [end] is found, and the returned maps
     * contain only the desired key.
     *
     * If [approxDist] is implemented, this function is actually A*.
     */
    private fun dijkstra(start: N, end: N? = null): DijkstraResult<N> {
        val distances = mutableMapOf<N, Long>()
        val previous = mutableMapOf<N, N?>()
        val priorityQueue = PriorityQueue<N>(compareBy { (distances[it] ?: 0L) + (approxDist(start, it) ?: 0L) })

        distances[start] = 0L
        priorityQueue.add(start)
        while (priorityQueue.isNotEmpty()) {
            val node = priorityQueue.poll()
            if (end != null && node == end)
                return DijkstraResult(mapOf(end to distances.getValue(end))) {
                    mapOf(end to spanningPath(previous, start, end)!!)
                }
            val distance = distances.getValue(node)
            getNeighbours(node).forEach { neighbour ->
                val newWeight = getWeight(node, neighbour)
                val newDistance = distance + newWeight
                if (newWeight < Long.MAX_VALUE && newDistance < (distances[neighbour] ?: Long.MAX_VALUE)) {
                    distances[neighbour] = newDistance
                    previous[neighbour] = node
                    priorityQueue.add(neighbour)
                }
            }
        }

        return DijkstraResult(distances) {
            distances.keys.associateWith {
                if (start == it) emptyList()
                else spanningPath(previous, start, it)!!
            }
        }
    }

    /**
     * Given a spanning tree rooted at [start] described by [edges] mapping nodes to their predecessors, returns the
     * path from [start] to [end], or `null` if [end] is not reachable from [start].
     *
     * You do not have to set [append].
     *
     * @see dijkstra
     */
    private tailrec fun spanningPath(edges: Map<N, N?>, start: N, end: N, append: List<N> = emptyList()): List<N>? {
        val node = edges[end]
        return when {
            append.isEmpty() && node == null -> null
            node == null -> listOf(end) + append
            else -> spanningPath(edges, start, node, listOf(end) + append)
        }
    }


    /**
     * Returns all paths starting from [start].
     */
    fun allPaths(start: N): Sequence<List<N>> {
        fun step(path: List<N>): Sequence<List<N>> =
            getNeighbours(path.last())
                .asSequence()
                .filter { it !in path }
                .flatMap { neighbor ->
                    val next = path + neighbor
                    sequenceOf(next) + step(next)
                }

        return step(listOf(start))
    }

    /**
     * Returns all unique paths with the given [start] and [end] points.
     */
    fun allPaths(start: N, end: N): Sequence<List<N>> {
        fun step(path: List<N>): Sequence<List<N>> =
            getNeighbours(path.last())
                .asSequence()
                .filter { it !in path }
                .flatMap { neighbor ->
                    val next = path + neighbor

                    if (neighbor == end) sequenceOf(next)
                    else step(next)
                }

        return step(listOf(start))
    }
}
