package com.fwdekker.std

import com.fwdekker.std.maths.naturalNumbersInt


/**
 * Monadically invokes [transform] for [repeats] times.
 */
fun <T> T.foldSelf(repeats: Int, transform: (T) -> T): T =
    (0..<repeats).fold(this) { acc, _ -> transform(acc) }

/**
 * Monadically invokes [transform] for [repeats] times, additionally given the iteration number.
 */
fun <T> T.foldSelfIndexed(repeats: Int, transform: (Int, T) -> T): T =
    (0..<repeats).fold(this) { acc, idx -> transform(idx, acc) }

/**
 * Monadically invokes [transform] for [repeats] times and returns all intermediate results.
 */
fun <T> T.runningFoldSelf(repeats: Int, transform: (T) -> T): Sequence<T> =
    (1..repeats).asSequence().runningFold(this) { temp, _ -> transform(temp) }

/**
 * Monadically invokes [transform] infinitely many times and returns all intermediate results.
 */
fun <T> T.runningFoldSelf(transform: (T) -> T): Sequence<T> =
    naturalNumbersInt().runningFold(this) { temp, _ -> transform(temp) }


/**
 * Repeatedly [transform]s and flat-maps every element until the size of the set no longer changes.
 */
fun <T> Set<T>.foldUntilEquilibrium(transform: (T) -> Iterable<T>): Set<T> {
    var state = this
    while (true) {
        val newState = state.flatMap(transform).toSet()
        if (newState.size == state.size)
            return newState
        state = newState
    }
}
