@file:Suppress("unused")

package com.fwdekker.std.maths

import java.math.BigDecimal
import java.math.BigInteger
import java.math.MathContext
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt


/**
 * Returns the L1 norm.
 */
@JvmName("intNorm1")
fun Iterable<Int>.norm1(): Int = sumOf(::abs)
@JvmName("intNorm1")
fun Pair<Int, Int>.norm1(): Int = abs(first) + abs(second)
@JvmName("intNorm1")
fun Triple<Int, Int, Int>.norm1(): Int = abs(first) + abs(second) + abs(third)

@JvmName("longNorm1")
fun Iterable<Long>.norm1(): Long = sumOf(::abs)
@JvmName("longNorm1")
fun Pair<Long, Long>.norm1(): Long = abs(first) + abs(second)
@JvmName("longNorm1")
fun Triple<Long, Long, Long>.norm1(): Long = abs(first) + abs(second) + abs(third)

@JvmName("floatNorm1")
fun Iterable<Float>.norm1(): Float = sumOf(::abs)
@JvmName("floatNorm1")
fun Pair<Float, Float>.norm1(): Float = abs(first) + abs(second)
@JvmName("floatNorm1")
fun Triple<Float, Float, Float>.norm1(): Float = abs(first) + abs(second) + abs(third)

@JvmName("doubleNorm1")
fun Iterable<Double>.norm1(): Double = sumOf(::abs)
@JvmName("doubleNorm1")
fun Pair<Double, Double>.norm1(): Double = abs(first) + abs(second)
@JvmName("doubleNorm1")
fun Triple<Double, Double, Double>.norm1(): Double = abs(first) + abs(second) + abs(third)

@JvmName("bigIntNorm1")
fun Iterable<BigInteger>.norm1(): BigInteger = sumOf(BigInteger::abs)
@JvmName("bigIntNorm1")
fun Pair<BigInteger, BigInteger>.norm1(): BigInteger = first.abs() + second.abs()
@JvmName("bigIntNorm1")
fun Triple<BigInteger, BigInteger, BigInteger>.norm1(): BigInteger = first.abs() + second.abs() + third.abs()

@JvmName("bigDecNorm1")
fun Iterable<BigDecimal>.norm1(): BigDecimal = sumOf(BigDecimal::abs)
@JvmName("bigDecNorm1")
fun Pair<BigDecimal, BigDecimal>.norm1(): BigDecimal = first.abs() + second.abs()
@JvmName("bigDecNorm1")
fun Triple<BigDecimal, BigDecimal, BigDecimal>.norm1(): BigDecimal = first.abs() + second.abs() + third.abs()

/**
 * Returns the L2 norm, i.e. the euclidian norm.
 */
@JvmName("intNorm2")
fun Iterable<Int>.norm2(): Double = toDoubles().norm2()
@JvmName("intNorm2")
fun Pair<Int, Int>.norm2(): Double = Pair(first.toDouble(), second.toDouble()).norm2()
@JvmName("intNorm2")
fun Triple<Int, Int, Int>.norm2(): Double = Triple(first.toDouble(), second.toDouble(), third.toDouble()).norm2()

@JvmName("longNorm2")
fun Iterable<Long>.norm2(): Double = toDoubles().norm2()
@JvmName("longNorm2")
fun Pair<Long, Long>.norm2(): Double = Pair(first.toDouble(), second.toDouble()).norm2()
@JvmName("longNorm2")
fun Triple<Long, Long, Long>.norm2(): Double = Triple(first.toDouble(), second.toDouble(), third.toDouble()).norm2()

@JvmName("floatNorm2")
fun Iterable<Float>.norm2(): Double = toDoubles().norm2()
@JvmName("floatNorm2")
fun Pair<Float, Float>.norm2(): Double = Pair(first.toDouble(), second.toDouble()).norm2()
@JvmName("floatNorm2")
fun Triple<Float, Float, Float>.norm2(): Double = Triple(first.toDouble(), second.toDouble(), third.toDouble()).norm2()

@JvmName("doubleNorm2")
fun Iterable<Double>.norm2(): Double = sqrt(sumOf { it.pow(2) })
@JvmName("doubleNorm2")
fun Pair<Double, Double>.norm2(): Double = sqrt(first.pow(2) + second.pow(2))
@JvmName("doubleNorm2")
fun Triple<Double, Double, Double>.norm2(): Double = sqrt(first.pow(2) + second.pow(2) + third.pow(2))

@JvmName("bigIntNorm2")
fun Iterable<BigInteger>.norm2(): BigInteger =
    sumOf { it.pow(2) }.sqrt()
@JvmName("bigIntNorm2")
fun Pair<BigInteger, BigInteger>.norm2(): BigInteger =
    (first.pow(2) + second.pow(2)).sqrt()
@JvmName("bigIntNorm2")
fun Triple<BigInteger, BigInteger, BigInteger>.norm2(): BigInteger =
    (first.pow(2) + second.pow(2) + third.pow(2)).sqrt()

@JvmName("bigDecNorm2")
fun Iterable<BigDecimal>.norm2(): BigDecimal =
    sumOf { it.pow(2) }.sqrt(MathContext.DECIMAL128)
@JvmName("bigDecNorm2")
fun Pair<BigDecimal, BigDecimal>.norm2(): BigDecimal =
    (first.pow(2) + second.pow(2)).sqrt(MathContext.DECIMAL128)
@JvmName("bigDecNorm2")
fun Triple<BigDecimal, BigDecimal, BigDecimal>.norm2(): BigDecimal =
    (first.pow(2) + second.pow(2) + third.pow(2)).sqrt(MathContext.DECIMAL128)
