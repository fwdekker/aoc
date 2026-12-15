package com.fwdekker.std

import com.fwdekker.std.collections.PeekingIterator
import com.fwdekker.std.collections.peeking
import com.fwdekker.std.collections.repeat
import com.fwdekker.std.collections.takeWhile
import com.fwdekker.std.maths.toInt
import com.fwdekker.std.maths.toInts
import java.math.BigDecimal
import java.math.BigInteger


/**
 * Returns the non-blank lines in this collection.
 */
private fun Collection<String>.filterNotBlank(): List<String> = filterNot(String::isBlank)

/**
 * Splits this string into lines, removing blank lines.
 */
fun String.linesNotBlank(): List<String> = lines().filterNotBlank()

/**
 * Splits this string into sections (as separated by [separator]), and each section into lines.
 */
fun String.sections(separator: String = "\n\n"): List<List<String>> = split(separator).map { it.lines() }


/**
 * Returns all non-blank whitespace-separated sections.
 */
fun String.allWords(): List<String> = split(Regex("\\s+")).filterNotBlank()

fun List<String>.allWords(): List<List<String>> = map { it.allWords() }


/**
 * Interprets each [Char] as a digit and converts it to an [Int].
 */
fun String.toDigits(): List<Int> = map { it.digitToInt() }

/**
 * Splits by [separator] and converts each entry to an [Int].
 */
fun String.toInts(separator: Char): List<Int> = toInts(separator.toString())
fun String.toInts(separator: String): List<Int> = split(separator).filterNotBlank().map { it.trim().toInt() }
fun String.toInts(separator: Regex): List<Int> = split(separator).filterNotBlank().map { it.trim().toInt() }

fun Sequence<String>.toInts(separator: Char): Sequence<List<Int>> = map { it.toInts(separator) }
fun Sequence<String>.toInts(separator: String): Sequence<List<Int>> = map { it.toInts(separator) }
fun Sequence<String>.toInts(separator: Regex): Sequence<List<Int>> = map { it.toInts(separator) }

fun Iterable<String>.toInts(separator: Char): List<List<Int>> = map { it.toInts(separator) }
fun Iterable<String>.toInts(separator: String): List<List<Int>> = map { it.toInts(separator) }
fun Iterable<String>.toInts(separator: Regex): List<List<Int>> = map { it.toInts(separator) }

/**
 * Returns all integers found in the string.
 */
fun String.allInts(): List<Int> = allLongs().toInts()

fun List<String>.allInts(): List<List<Int>> = map { it.allInts() }

/**
 * Splits by [separator] and converts each entry to a [Long].
 */
fun String.toLongs(separator: Char): List<Long> = toLongs(separator.toString())
fun String.toLongs(separator: String): List<Long> = split(separator).filterNotBlank().map { it.trim().toLong() }
fun String.toLongs(separator: Regex): List<Long> = split(separator).filterNotBlank().map { it.trim().toLong() }

fun Sequence<String>.toLongs(separator: Char): Sequence<List<Long>> = map { it.toLongs(separator) }
fun Sequence<String>.toLongs(separator: String): Sequence<List<Long>> = map { it.toLongs(separator) }
fun Sequence<String>.toLongs(separator: Regex): Sequence<List<Long>> = map { it.toLongs(separator) }

fun Iterable<String>.toLongs(separator: Char): List<List<Long>> = map { it.toLongs(separator) }
fun Iterable<String>.toLongs(separator: String): List<List<Long>> = map { it.toLongs(separator) }
fun Iterable<String>.toLongs(separator: Regex): List<List<Long>> = map { it.toLongs(separator) }

/**
 * Returns all longs found in the string.
 */
fun String.allLongs(): List<Long> = Regex("-?(?=\\d)?\\d+").findAll(this).map { it.value.toLong() }.toList()

fun List<String>.allLongs(): List<List<Long>> = map { it.allLongs() }

/**
 * Splits by [separator] and converts each entry to a [BigInteger].
 */
fun String.toBigIntegers(separator: Char): List<BigInteger> = toBigIntegers(separator.toString())
fun String.toBigIntegers(separator: String): List<BigInteger> =
    split(separator).filterNotBlank().map { it.trim().toBigInteger() }

fun String.toBigIntegers(separator: Regex): List<BigInteger> =
    split(separator).filterNotBlank().map { it.trim().toBigInteger() }

fun Sequence<String>.toBigIntegers(separator: Char): Sequence<List<BigInteger>> = map { it.toBigIntegers(separator) }
fun Sequence<String>.toBigIntegers(separator: String): Sequence<List<BigInteger>> = map { it.toBigIntegers(separator) }
fun Sequence<String>.toBigIntegers(separator: Regex): Sequence<List<BigInteger>> = map { it.toBigIntegers(separator) }

fun Iterable<String>.toBigIntegers(separator: Char): List<List<BigInteger>> = map { it.toBigIntegers(separator) }
fun Iterable<String>.toBigIntegers(separator: String): List<List<BigInteger>> = map { it.toBigIntegers(separator) }
fun Iterable<String>.toBigIntegers(separator: Regex): List<List<BigInteger>> = map { it.toBigIntegers(separator) }

/**
 * Splits by [separator] and converts each entry to a [BigDecimal].
 */
fun String.toBigDecimals(separator: Char): List<BigDecimal> = toBigDecimals(separator.toString())
fun String.toBigDecimals(separator: String): List<BigDecimal> =
    split(separator).filterNotBlank().map { it.trim().toBigDecimal() }

fun String.toBigDecimals(separator: Regex): List<BigDecimal> =
    split(separator).filterNotBlank().map { it.trim().toBigDecimal() }

fun Sequence<String>.toBigDecimals(separator: Char): Sequence<List<BigDecimal>> = map { it.toBigDecimals(separator) }
fun Sequence<String>.toBigDecimals(separator: String): Sequence<List<BigDecimal>> = map { it.toBigDecimals(separator) }
fun Sequence<String>.toBigDecimals(separator: Regex): Sequence<List<BigDecimal>> = map { it.toBigDecimals(separator) }

fun Iterable<String>.toBigDecimals(separator: Char): List<List<BigDecimal>> = map { it.toBigDecimals(separator) }
fun Iterable<String>.toBigDecimals(separator: String): List<List<BigDecimal>> = map { it.toBigDecimals(separator) }
fun Iterable<String>.toBigDecimals(separator: Regex): List<List<BigDecimal>> = map { it.toBigDecimals(separator) }


/**
 * Returns `true` if and only if this string is a palindrome.
 */
fun String.isPalindrome(): Boolean = this == this.reversed()

/**
 * Invokes [joinToString] to transform and join the chars making up the string.
 */
fun String.joinToString(
    separator: CharSequence = ", ",
    prefix: CharSequence = "",
    postfix: CharSequence = "",
    limit: Int = -1,
    truncated: CharSequence = "...",
    transform: ((Char) -> CharSequence)? = null,
): String = this.toList().joinToString(separator, prefix, postfix, limit, truncated, transform)

/**
 * Sorts the characters in the string.
 */
fun String.sorted(): String =
    toCharArray().sortedArray().concatToString()

/**
 * Sorts the characters in the string in descending order.
 */
fun String.sortedDescending(): String =
    toCharArray().sortedArrayDescending().concatToString()

/**
 * Repeats this character by the given [amount].
 *
 * @throws IllegalArgumentException if [amount] is negative
 */
fun Char.repeat(amount: Int): String = "$this".repeat(amount)

/**
 * Repeats this string [amount] times and joins the repetitions with [separator].
 *
 * @throws IllegalArgumentException if [amount] is negative
 */
fun String.repeat(amount: Int, separator: String = ""): String =
    listOf(this).repeat(amount).joinToString(separator = separator)


/**
 * Returns the substring before the first occurrence of [needle].
 *
 * @throws IllegalArgumentException if the needle could not be found
 */
fun String.takeBefore(needle: String): String = splitAt(needle).first

/**
 * Returns the substring after the first occurrence of [needle].
 *
 * @throws IllegalArgumentException if the needle could not be found
 */
fun String.takeAfter(needle: String): String = splitAt(needle).second

/**
 * Splits this string into two parts at [index].
 *
 * @throws IllegalArgumentException if [index] is negative
 */
fun String.splitAtIndex(index: Int): Pair<String, String> = take(index) to drop(index)

/**
 * Invokes [splitAtIndex] at the first occurrence of the [delimiter].
 *
 * @throws IllegalArgumentException if [delimiter] could not be found
 */
fun String.splitAt(delimiter: Char): Pair<String, String> = splitAtIndex(indexOf(delimiter))

/**
 * Returns the substrings before and after the first occurrence of the [delimiter].
 *
 * @throws IllegalArgumentException if [delimiter] could not be found
 */
fun String.splitAt(delimiter: String): Pair<String, String> {
    val index = indexOf(delimiter)
    require(index >= 0) { "Delimiter '$delimiter' not found in '$this'." }

    return take(index) to drop(index + delimiter.length)
}


/**
 * Imposes natural sorting order over strings, so that `Foo10` comes after `Foo2`.
 */
fun String.naturalCompareTo(that: String): Int {
    fun PeekingIterator<Char>.nextPart(): String =
        if (peek().isDigit()) takeWhile { it.isDigit() }.joinToString("")
        else next().toString()

    fun String.partCompareTo(that: String): Int {
        val thisIsNumeric = this[0].isDigit()
        val thatIsNumeric = that[0].isDigit()
        require(this.length == 1 || thisIsNumeric)
        require(that.length == 1 || thatIsNumeric)

        return if (thisIsNumeric && thatIsNumeric) this.toLong().compareTo(that.toLong())
        else (this[0].code + thisIsNumeric.toInt() * 1000).compareTo(that[0].code + thatIsNumeric.toInt() * 1000)
    }


    val aIter = this.iterator().peeking()
    val bIter = that.iterator().peeking()

    while (aIter.hasNext() && bIter.hasNext()) {
        aIter.nextPart().partCompareTo(bIter.nextPart())
            .also { if (it != 0) return it }
    }

    return aIter.hasNext().compareTo(bIter.hasNext())
}
