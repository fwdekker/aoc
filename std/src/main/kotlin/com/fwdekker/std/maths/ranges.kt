package com.fwdekker.std.maths

import com.fwdekker.std.collections.swap
import java.math.BigInteger


/**
 * A range of [BigInteger]s.
 */
class BigIntegerRange(
    override val start: BigInteger,
    override val endInclusive: BigInteger,
) : ClosedRange<BigInteger>, Iterable<BigInteger> {
    override operator fun iterator(): Iterator<BigInteger> =
        iterator {
            var current = start
            while (current <= endInclusive) yield(current++)
        }
}

/**
 * Creates a [BigIntegerRange] from [this] up to and including [endInclusive].
 */
fun BigInteger.rangeTo(endInclusive: BigInteger): BigIntegerRange = BigIntegerRange(this, endInclusive)

/**
 * Creates a [BigIntegerRange] from [this] up to but excluding [endExclusive].
 */
fun BigInteger.rangeUntil(endExclusive: BigInteger): BigIntegerRange = BigIntegerRange(this, endExclusive.dec())


/**
 * Creates a range from [Pair.first] up to and including [Pair.second].
 */
fun Pair<Int, Int>.asRangeTo(): IntRange = first..second

fun Pair<Long, Long>.asRangeTo(): LongRange = first..second

fun Pair<BigInteger, BigInteger>.asRangeTo(): BigIntegerRange = first.rangeTo(second)

/**
 * Creates a range from [Pair.first] up to and excluding [Pair.second].
 */
fun Pair<Int, Int>.asRangeUntil(): IntRange = first..<second

fun Pair<Long, Long>.asRangeUntil(): LongRange = first..<second

fun Pair<BigInteger, BigInteger>.asRangeUntil(): BigIntegerRange = first.rangeUntil(second)


/**
 * Returns the subrange up to and including [value].
 */
fun IntRange.filterLeq(value: Int): IntRange = first..min(last, value)
fun LongRange.filterLeq(value: Long): LongRange = first..min(last, value)

/**
 * Returns the subrange up to but excluding [value].
 */
fun IntRange.filterLe(value: Int): IntRange = filterLeq(value - 1)
fun LongRange.filterLe(value: Long): LongRange = filterLeq(value - 1L)

/**
 * Returns the subrange down to and including [value].
 */
fun IntRange.filterGeq(value: Int): IntRange = max(first, value)..last
fun LongRange.filterGeq(value: Long): LongRange = max(first, value)..last

/**
 * Returns the subrange down to but excluding [value].
 */
fun IntRange.filterGr(value: Int): IntRange = filterGeq(value + 1)
fun LongRange.filterGr(value: Long): LongRange = filterGeq(value + 1L)

/**
 * Returns `range <= divider` and `range > divider`.
 */
fun IntRange.splitLeq(divider: Int): Pair<IntRange, IntRange> = Pair(filterLeq(divider), filterGr(divider))
fun LongRange.splitLeq(divider: Long): Pair<LongRange, LongRange> = Pair(filterLeq(divider), filterGr(divider))

/**
 * Returns `range < divider` and `range >= divider`.
 */
fun IntRange.splitLe(divider: Int): Pair<IntRange, IntRange> = splitLeq(divider - 1)
fun LongRange.splitLe(divider: Long): Pair<LongRange, LongRange> = splitLeq(divider - 1)

/**
 * Returns `range >= divider` and `range < divider`.
 */
fun IntRange.splitGeq(divider: Int): Pair<IntRange, IntRange> = splitLe(divider).swap()
fun LongRange.splitGeq(divider: Long): Pair<LongRange, LongRange> = splitLe(divider).swap()

/**
 * Returns `range > divider` and `range <= divider`.
 */
fun IntRange.splitGr(divider: Int): Pair<IntRange, IntRange> = splitLeq(divider).swap()
fun LongRange.splitGr(divider: Long): Pair<LongRange, LongRange> = splitLeq(divider).swap()

/**
 * Returns the range of values that lies in both [this] and [that].
 */
fun IntRange.overlap(that: IntRange): IntRange =
    kotlin.math.max(this.first, that.first)..kotlin.math.min(this.last, that.last)

fun LongRange.overlap(that: LongRange): LongRange =
    kotlin.math.max(this.first, that.first)..kotlin.math.min(this.last, that.last)

/**
 * Returns `true` if and only if [this] and [that] share at least one common value.
 */
fun IntRange.overlaps(that: IntRange): Boolean = overlap(that).isNotEmpty()
fun LongRange.overlaps(that: LongRange): Boolean = overlap(that).isNotEmpty()

/**
 * Returns zero, one, or two ranges that together consist of all values in [this] that are not in [that].
 */
fun IntRange.without(that: IntRange): List<IntRange> =
    listOf(
        this.first..kotlin.math.min(this.last, that.first - 1),
        kotlin.math.max(this.first, that.last + 1)..this.last
    ).filter { it.isNotEmpty() }

fun LongRange.without(that: LongRange): List<LongRange> =
    listOf(
        this.first..kotlin.math.min(this.last, that.first - 1),
        kotlin.math.max(this.first, that.last + 1)..this.last
    ).filter { it.isNotEmpty() }

/**
 * Increases the start and end of the range by [by].
 */
fun IntRange.shift(by: Int): IntRange = first + by..last + by
fun LongRange.shift(by: Long): LongRange = first + by..last + by

/**
 * Multiplies the start and end of the range by [by].
 */
fun IntRange.scale(by: Int): IntRange = if (by < 0) last * by..first * by else first * by..last * by
fun LongRange.scale(by: Long): LongRange = if (by < 0L) last * by..first * by else first * by..last * by

/**
 * Combines ranges where they overlap or are directly next to each other.
 */
@JvmName("intSimplify")
fun Iterable<IntRange>.simplify(): List<IntRange> {
    val ranges = mutableListOf<IntRange>()
    for (range in filter { it.isNotEmpty() }.sortedBy { it.first }) {
        val last = ranges.lastOrNull()
        if (last == null || range.first > last.last + 1)
            ranges.add(range)
        else
            ranges[ranges.size - 1] = last.first..range.last
    }
    return ranges
}

@JvmName("longSimplify")
fun Iterable<LongRange>.simplify(): List<LongRange> {
    val ranges = mutableListOf<LongRange>()
    for (range in filter { it.isNotEmpty() }.sortedBy { it.first }) {
        val last = ranges.lastOrNull()
        if (last == null || range.first > last.last + 1)
            ranges.add(range)
        else
            ranges[ranges.size - 1] = last.first..range.last
    }
    return ranges
}


/**
 * Returns the number of elements in the range.
 */
fun IntRange.size(): Int = max(0, last - first + 1)
fun LongRange.size(): Long = max(0L, last - first + 1L)

/**
 * Returns true if and only if the range is not empty.
 */
fun IntRange.isNotEmpty(): Boolean = !isEmpty()
fun LongRange.isNotEmpty(): Boolean = !isEmpty()

/**
 * Returns `true` if and only if this range contains the given [value].
 */
operator fun IntRange.contains(value: Double): Boolean = first <= value && value <= last
operator fun IntRange.contains(value: Float): Boolean = first <= value && value <= last

operator fun LongRange.contains(value: Float): Boolean = first <= value && value <= last
operator fun LongRange.contains(value: Double): Boolean = first <= value && value <= last
