@file:Suppress("unused")

package com.fwdekker.std.maths

import com.fwdekker.std.collections.associateByIndex
import com.fwdekker.std.collections.indicesOf
import com.fwdekker.std.collections.map
import com.fwdekker.std.collections.neverNull
import com.fwdekker.std.grid.transpose
import java.math.BigDecimal
import java.math.BigInteger
import java.math.MathContext
import kotlin.math.abs


/**
 * Various sizes of vectors.
 */
typealias Vec<T> = List<T>
typealias Vec2<T> = Pair<T, T>
typealias Vec3<T> = Triple<T, T, T>
typealias MutVec<T> = MutableList<T>

/**
 * Creates a deep copy.
 */
@JvmName("vecCopy")
fun <T> Vec<T>.copy(): Vec<T> = toList()

/**
 * Creates a deep copy that is mutable.
 */
@JvmName("vecMutCopy")
fun <T> Vec<T>.mutCopy(): MutVec<T> = toMutableList()

/**
 * Forces the vector into a size-2 or size-3 vector, or raises an error if the vector does not have exactly two
 * elements.
 */
fun <T> Vec<T>.asVec2(): Vec2<T> =
    if (size == 2) Vec2(this[0], this[1]) else error("Cannot convert size-$size vector to Vec2.")
fun <T> Vec<T>.asVec3(): Vec3<T> =
    if (size == 3) Vec3(this[0], this[1], this[2]) else error("Cannot convert size-$size vector to Vec3.")

/**
 * Transposes this vector.
 */
val <T> Vec<T>.T: Mat<T> @JvmName("vecTranspose") get() = map(::listOf)
val <T> Vec2<T>.T: Mat<T> get() = listOf(listOf(first), listOf(second))
val <T> Vec3<T>.T: Mat<T> get() = listOf(listOf(first), listOf(second), listOf(third))

/**
 * Concatenates vectors.
 */
fun <T> Vec<T>.cat(that: Vec<T>): Vec<T> = this + that
fun <T> Vec<T>.cat(that: Vec2<T>): Vec<T> = this + that.toList()
fun <T> Vec<T>.cat(that: Vec3<T>): Vec<T> = this + that.toList()

fun <T> Vec2<T>.cat(that: Vec<T>): Vec<T> = toList().cat(that)
fun <T> Vec2<T>.cat(that: Vec2<T>): Vec<T> = toList().cat(that)
fun <T> Vec2<T>.cat(that: Vec3<T>): Vec<T> = toList().cat(that)

fun <T> Vec3<T>.cat(that: Vec<T>): Vec<T> = toList().cat(that)
fun <T> Vec3<T>.cat(that: Vec2<T>): Vec<T> = toList().cat(that)
fun <T> Vec3<T>.cat(that: Vec3<T>): Vec<T> = toList().cat(that)

/**
 * Creates a total ordering over all vectors, comparing them element-wise and returning the first non-zero comparison
 * of elements.
 */
operator fun <T : Comparable<T>> Vec<T>.compareTo(that: Vec<T>): Int {
    val zipped = (this zip that)
    for ((a, b) in zipped) {
        val compared = a.compareTo(b)
        if (compared != 0) return compared
    }
    return 0
}

operator fun <T : Comparable<T>> Vec2<T>.compareTo(that: Vec2<T>): Int {
    val first = this.first.compareTo(that.first)
    if (first != 0) return first
    return this.second.compareTo(that.second)
}

operator fun <T : Comparable<T>> Vec3<T>.compareTo(that: Vec3<T>): Int {
    val first = this.first.compareTo(that.first)
    if (first != 0) return first
    val second = this.second.compareTo(that.second)
    if (second != 0) return second
    return this.third.compareTo(that.third)
}

/**
 * Zips and maps two vectors into a new vector.
 */
private inline fun <T, U> Vec<T>.zipMap(that: Vec<T>, transform: (T, T) -> U): Vec<U> {
    require(this.size == that.size) { "Cannot zip two vectors of difference sizes." }
    return indices.map { transform(this[it], that[it]) }
}

private inline fun <T, U> Vec2<T>.zipMap(that: Vec2<T>, transform: (T, T) -> U): Vec2<U> =
    Vec2(transform(first, that.first), transform(second, that.second))

private inline fun <T, U> Vec3<T>.zipMap(that: Vec3<T>, transform: (T, T) -> U): Vec3<U> =
    Vec3(transform(first, that.first), transform(second, that.second), transform(third, that.third))

/**
 * Transforms all elements in-place.
 */
@JvmName("vecTransform")
private inline fun <T> MutVec<T>.transform(transform: (T) -> T) =
    indices.forEach { set(it, transform(get(it))) }

/**
 * Zips with [that] and transforms all elements in-place.
 */
@JvmName("vecZipTransform")
private inline fun <T> MutVec<T>.zipTransform(that: Vec<T>, transform: (T, T) -> T) =
    indices.forEach { set(it, transform(this[it], that[it])) }


/**
 * Typed vectors.
 */
typealias IVec = Vec<Int>
typealias IVec2 = Vec2<Int>
typealias IVec3 = Vec3<Int>
typealias IMutVec = MutVec<Int>

typealias LVec = Vec<Long>
typealias LVec2 = Vec2<Long>
typealias LVec3 = Vec3<Long>
typealias LMutVec = MutVec<Long>

typealias FVec = Vec<Float>
typealias FVec2 = Vec2<Float>
typealias FVec3 = Vec3<Float>
typealias FMutVec = MutVec<Float>

typealias DVec = Vec<Double>
typealias DVec2 = Vec2<Double>
typealias DVec3 = Vec3<Double>
typealias DMutVec = MutVec<Double>

typealias BIVec = Vec<BigInteger>
typealias BIVec2 = Vec2<BigInteger>
typealias BIVec3 = Vec3<BigInteger>
typealias BIMutVec = MutVec<BigInteger>

typealias BDVec = Vec<BigDecimal>
typealias BDVec2 = Vec2<BigDecimal>
typealias BDVec3 = Vec3<BigDecimal>
typealias BDMutVec = MutVec<BigDecimal>

/**
 * Negates all elements of the vector.
 */
@JvmName("intVegNeg")
fun IVec.vecNeg(): IVec = map(Int::unaryMinus)
@JvmName("intVegNeg")
fun IVec2.vecNeg(): IVec2 = map(Int::unaryMinus)
@JvmName("intVegNeg")
fun IVec3.vecNeg(): IVec3 = map(Int::unaryMinus)

@JvmName("longVegNeg")
fun LVec.vecNeg(): LVec = map(Long::unaryMinus)
@JvmName("longVegNeg")
fun LVec2.vecNeg(): LVec2 = map(Long::unaryMinus)
@JvmName("longVegNeg")
fun LVec3.vecNeg(): LVec3 = map(Long::unaryMinus)

@JvmName("floatVegNeg")
fun FVec.vecNeg(): FVec = map(Float::unaryMinus)
@JvmName("floatVegNeg")
fun FVec2.vecNeg(): FVec2 = map(Float::unaryMinus)
@JvmName("floatVegNeg")
fun FVec3.vecNeg(): FVec3 = map(Float::unaryMinus)

@JvmName("doubleVegNeg")
fun DVec.vecNeg(): DVec = map(Double::unaryMinus)
@JvmName("doubleVegNeg")
fun DVec2.vecNeg(): DVec2 = map(Double::unaryMinus)
@JvmName("doubleVegNeg")
fun DVec3.vecNeg(): DVec3 = map(Double::unaryMinus)

@JvmName("bigIntVegNeg")
fun BIVec.vecNeg(): BIVec = map(BigInteger::unaryMinus)
@JvmName("bigIntVegNeg")
fun BIVec2.vecNeg(): BIVec2 = map(BigInteger::unaryMinus)
@JvmName("bigIntVegNeg")
fun BIVec3.vecNeg(): BIVec3 = map(BigInteger::unaryMinus)

@JvmName("bigDecVegNeg")
fun BDVec.vecNeg(): BDVec = map(BigDecimal::unaryMinus)
@JvmName("bigDecVegNeg")
fun BDVec2.vecNeg(): BDVec2 = map(BigDecimal::unaryMinus)
@JvmName("bigDecVegNeg")
fun BDVec3.vecNeg(): BDVec3 = map(BigDecimal::unaryMinus)

/**
 * Replaces all elements with its negated counterpart.
 */
@JvmName("intMutVecNeg")
fun IMutVec.mutVecNeg() = transform(Int::unaryMinus)
@JvmName("longMutVecNeg")
fun LMutVec.mutVecNeg() = transform(Long::unaryMinus)
@JvmName("floatMutVecNeg")
fun FMutVec.mutVecNeg() = transform(Float::unaryMinus)
@JvmName("doubleMutVecNeg")
fun DMutVec.mutVecNeg() = transform(Double::unaryMinus)
@JvmName("bigIntMutVecNeg")
fun BIMutVec.mutVecNeg() = transform(BigInteger::unaryMinus)
@JvmName("bigDecMutVecNeg")
fun BDMutVec.mutVecNeg() = transform(BigDecimal::unaryMinus)

/**
 * Adds elements at identical indices.
 */
@JvmName("intVecPlus")
fun IVec.vecPlus(that: IVec): IVec = zipMap(that, Int::plus)
@JvmName("intVecPlus")
fun IVec2.vecPlus(that: IVec2): IVec2 = zipMap(that, Int::plus)
@JvmName("intVecPlus")
fun IVec3.vecPlus(that: IVec3): IVec3 = zipMap(that, Int::plus)

@JvmName("longVecPlus")
fun LVec.vecPlus(that: LVec): LVec = zipMap(that, Long::plus)
@JvmName("longVecPlus")
fun LVec2.vecPlus(that: LVec2): LVec2 = zipMap(that, Long::plus)
@JvmName("longVecPlus")
fun LVec3.vecPlus(that: LVec3): LVec3 = zipMap(that, Long::plus)

@JvmName("floatVecPlus")
fun FVec.vecPlus(that: FVec): FVec = zipMap(that, Float::plus)
@JvmName("floatVecPlus")
fun FVec2.vecPlus(that: FVec2): FVec2 = zipMap(that, Float::plus)
@JvmName("floatVecPlus")
fun FVec3.vecPlus(that: FVec3): FVec3 = zipMap(that, Float::plus)

@JvmName("doubleVecPlus")
fun DVec.vecPlus(that: DVec): DVec = zipMap(that, Double::plus)
@JvmName("doubleVecPlus")
fun DVec2.vecPlus(that: DVec2): DVec2 = zipMap(that, Double::plus)
@JvmName("doubleVecPlus")
fun DVec3.vecPlus(that: DVec3): DVec3 = zipMap(that, Double::plus)

@JvmName("bigIntVecPlus")
fun BIVec.vecPlus(that: BIVec): BIVec = zipMap(that, BigInteger::plus)
@JvmName("bigIntVecPlus")
fun BIVec2.vecPlus(that: BIVec2): BIVec2 = zipMap(that, BigInteger::plus)
@JvmName("bigIntVecPlus")
fun BIVec3.vecPlus(that: BIVec3): BIVec3 = zipMap(that, BigInteger::plus)

@JvmName("bigDecVecPlus")
fun BDVec.vecPlus(that: BDVec): BDVec = zipMap(that, BigDecimal::plus)
@JvmName("bigDecVecPlus")
fun BDVec2.vecPlus(that: BDVec2): BDVec2 = zipMap(that, BigDecimal::plus)
@JvmName("bigDecVecPlus")
fun BDVec3.vecPlus(that: BDVec3): BDVec3 = zipMap(that, BigDecimal::plus)

/**
 * Adds elements at identical indices, in-place in `this`.
 */
@JvmName("intMutVecPlus")
fun IMutVec.mutVecPlus(that: IVec) = zipTransform(that, Int::plus)
@JvmName("longMutVecPlus")
fun LMutVec.mutVecPlus(that: LVec) = zipTransform(that, Long::plus)
@JvmName("floatMutVecPlus")
fun FMutVec.mutVecPlus(that: FVec) = zipTransform(that, Float::plus)
@JvmName("doubleMutVecPlus")
fun DMutVec.mutVecPlus(that: DVec) = zipTransform(that, Double::plus)
@JvmName("bigIntMutVecPlus")
fun BIMutVec.mutVecPlus(that: BIVec) = zipTransform(that, BigInteger::plus)
@JvmName("bigDecMutVecPlus")
fun BDMutVec.mutVecPlus(that: BDVec) = zipTransform(that, BigDecimal::plus)

/**
 * Subtracts elements at identical indices.
 */
@JvmName("intVecMinus")
fun IVec.vecMinus(that: IVec): IVec = vecPlus(that.vecNeg())
@JvmName("intVecMinus")
fun IVec2.vecMinus(that: IVec2): IVec2 = vecPlus(that.vecNeg())
@JvmName("intVecMinus")
fun IVec3.vecMinus(that: IVec3): IVec3 = vecPlus(that.vecNeg())

@JvmName("longVecMinus")
fun LVec.vecMinus(that: LVec): LVec = vecPlus(that.vecNeg())
@JvmName("longVecMinus")
fun LVec2.vecMinus(that: LVec2): LVec2 = vecPlus(that.vecNeg())
@JvmName("longVecMinus")
fun LVec3.vecMinus(that: LVec3): LVec3 = vecPlus(that.vecNeg())

@JvmName("floatVecMinus")
fun FVec.vecMinus(that: FVec): FVec = vecPlus(that.vecNeg())
@JvmName("floatVecMinus")
fun FVec2.vecMinus(that: FVec2): FVec2 = vecPlus(that.vecNeg())
@JvmName("floatVecMinus")
fun FVec3.vecMinus(that: FVec3): FVec3 = vecPlus(that.vecNeg())

@JvmName("doubleVecMinus")
fun DVec.vecMinus(that: DVec): DVec = vecPlus(that.vecNeg())
@JvmName("doubleVecMinus")
fun DVec2.vecMinus(that: DVec2): DVec2 = vecPlus(that.vecNeg())
@JvmName("doubleVecMinus")
fun DVec3.vecMinus(that: DVec3): DVec3 = vecPlus(that.vecNeg())

@JvmName("bigIntVecMinus")
fun BIVec.vecMinus(that: BIVec): BIVec = vecPlus(that.vecNeg())
@JvmName("bigIntVecMinus")
fun BIVec2.vecMinus(that: BIVec2): BIVec2 = vecPlus(that.vecNeg())
@JvmName("bigIntVecMinus")
fun BIVec3.vecMinus(that: BIVec3): BIVec3 = vecPlus(that.vecNeg())

@JvmName("bigDecVecMinus")
fun BDVec.vecMinus(that: BDVec): BDVec = vecPlus(that.vecNeg())
@JvmName("bigDecVecMinus")
fun BDVec2.vecMinus(that: BDVec2): BDVec2 = vecPlus(that.vecNeg())
@JvmName("bigDecVecMinus")
fun BDVec3.vecMinus(that: BDVec3): BDVec3 = vecPlus(that.vecNeg())

/**
 * Subtracts elements at identical indices, in-place in `this`.
 */
@JvmName("intMutVecMinus")
fun IMutVec.mutVecMinus(that: IVec) = zipTransform(that, Int::minus)
@JvmName("longMutVecMinus")
fun LMutVec.mutVecMinus(that: LVec) = zipTransform(that, Long::minus)
@JvmName("floatMutVecMinus")
fun FMutVec.mutVecMinus(that: FVec) = zipTransform(that, Float::minus)
@JvmName("doubleMutVecMinus")
fun DMutVec.mutVecMinus(that: DVec) = zipTransform(that, Double::minus)
@JvmName("bigIntMutVecMinus")
fun BIMutVec.mutVecMinus(that: BIVec) = zipTransform(that, BigInteger::minus)
@JvmName("bigDecMutVecMinus")
fun BDMutVec.mutVecMinus(that: BDVec) = zipTransform(that, BigDecimal::minus)

/**
 * Multiplies each element by the given factor.
 */
@JvmName("intVecTimes")
fun IVec.vecTimes(factor: Int): IVec = map { it * factor }
@JvmName("intVecTimes")
fun IVec2.vecTimes(factor: Int): IVec2 = map { it * factor }
@JvmName("intVecTimes")
fun IVec3.vecTimes(factor: Int): IVec3 = map { it * factor }

@JvmName("longVecTimes")
fun LVec.vecTimes(factor: Long): LVec = map { it * factor }
@JvmName("longVecTimes")
fun LVec2.vecTimes(factor: Long): LVec2 = map { it * factor }
@JvmName("longVecTimes")
fun LVec3.vecTimes(factor: Long): LVec3 = map { it * factor }

@JvmName("floatVecTimes")
fun FVec.vecTimes(factor: Float): FVec = map { it * factor }
@JvmName("floatVecTimes")
fun FVec2.vecTimes(factor: Float): FVec2 = map { it * factor }
@JvmName("floatVecTimes")
fun FVec3.vecTimes(factor: Float): FVec3 = map { it * factor }

@JvmName("doubleVecTimes")
fun DVec.vecTimes(factor: Double): DVec = map { it * factor }
@JvmName("doubleVecTimes")
fun DVec2.vecTimes(factor: Double): DVec2 = map { it * factor }
@JvmName("doubleVecTimes")
fun DVec3.vecTimes(factor: Double): DVec3 = map { it * factor }

@JvmName("bigIntVecTimes")
fun BIVec.vecTimes(factor: BigInteger): BIVec = map { it * factor }
@JvmName("bigIntVecTimes")
fun BIVec2.vecTimes(factor: BigInteger): BIVec2 = map { it * factor }
@JvmName("bigIntVecTimes")
fun BIVec3.vecTimes(factor: BigInteger): BIVec3 = map { it * factor }

@JvmName("bigDecVecTimes")
fun BDVec.vecTimes(factor: BigDecimal): BDVec = map { it * factor }
@JvmName("bigDecVecTimes")
fun BDVec2.vecTimes(factor: BigDecimal): BDVec2 = map { it * factor }
@JvmName("bigDecVecTimes")
fun BDVec3.vecTimes(factor: BigDecimal): BDVec3 = map { it * factor }

/**
 * Multiplies each element by the given factor in-place.
 */
@JvmName("intMutVecTimes")
fun IMutVec.mutVecTimes(factor: Int) = transform {it * factor}
@JvmName("longMutVecTimes")
fun LMutVec.mutVecTimes(factor: Long) = transform {it * factor}
@JvmName("floatMutVecTimes")
fun FMutVec.mutVecTimes(factor: Float) = transform {it * factor}
@JvmName("doubleMutVecTimes")
fun DMutVec.mutVecTimes(factor: Double) = transform {it * factor}
@JvmName("bigIntMutVecTimes")
fun BIMutVec.mutVecTimes(factor: BigInteger) = transform {it * factor}
@JvmName("bigDecMutVecTimes")
fun BDMutVec.mutVecTimes(factor: BigDecimal) = transform {it * factor}

/**
 * Divides each element by the given value.
 */
@JvmName("intVecDivide")
fun IVec.vecDivide(factor: Int): IVec = map { it / factor }
@JvmName("intVecDivide")
fun IVec2.vecDivide(factor: Int): IVec2 = map { it / factor }
@JvmName("intVecDivide")
fun IVec3.vecDivide(factor: Int): IVec3 = map { it / factor }

@JvmName("longVecDivide")
fun LVec.vecDivide(factor: Long): LVec = map { it / factor }
@JvmName("longVecDivide")
fun LVec2.vecDivide(factor: Long): LVec2 = map { it / factor }
@JvmName("longVecDivide")
fun LVec3.vecDivide(factor: Long): LVec3 = map { it / factor }

@JvmName("floatVecDivide")
fun FVec.vecDivide(factor: Float): FVec = map { it / factor }
@JvmName("floatVecDivide")
fun FVec2.vecDivide(factor: Float): FVec2 = map { it / factor }
@JvmName("floatVecDivide")
fun FVec3.vecDivide(factor: Float): FVec3 = map { it / factor }

@JvmName("doubleVecDivide")
fun DVec.vecDivide(factor: Double): DVec = map { it / factor }
@JvmName("doubleVecDivide")
fun DVec2.vecDivide(factor: Double): DVec2 = map { it / factor }
@JvmName("doubleVecDivide")
fun DVec3.vecDivide(factor: Double): DVec3 = map { it / factor }

@JvmName("bigIntVecDivide")
fun BIVec.vecDivide(factor: BigInteger): BIVec = map { it / factor }
@JvmName("bigIntVecDivide")
fun BIVec2.vecDivide(factor: BigInteger): BIVec2 = map { it / factor }
@JvmName("bigIntVecDivide")
fun BIVec3.vecDivide(factor: BigInteger): BIVec3 = map { it / factor }

@JvmName("bigDecVecDivide")
fun BDVec.vecDivide(factor: BigDecimal): BDVec = map { it.divide(factor, MathContext.DECIMAL128) }
@JvmName("bigDecVecDivide")
fun BDVec2.vecDivide(factor: BigDecimal): BDVec2 = map { it.divide(factor, MathContext.DECIMAL128) }
@JvmName("bigDecVecDivide")
fun BDVec3.vecDivide(factor: BigDecimal): BDVec3 = map { it.divide(factor, MathContext.DECIMAL128) }

/**
 * Divides each element by the given value in-place.
 */
@JvmName("intMutVecDivide")
fun IMutVec.mutVecDivide(factor: Int) = transform { it / factor }
@JvmName("longMutVecDivide")
fun LMutVec.mutVecDivide(factor: Long) = transform { it / factor }
@JvmName("floatMutVecDivide")
fun FMutVec.mutVecDivide(factor: Float) = transform { it / factor }
@JvmName("doubleMutVecDivide")
fun DMutVec.mutVecDivide(factor: Double) = transform { it / factor }
@JvmName("bigIntMutVecDivide")
fun BIMutVec.mutVecDivide(factor: BigInteger) = transform { it / factor }
@JvmName("bigDecMutVecDivide")
fun BDMutVec.mutVecDivide(factor: BigDecimal) = transform { it.divide(factor, MathContext.DECIMAL128) }

/**
 * Calculates the dot product of [this] with [that].
 */
@JvmName("intVecDot")
fun IVec.vecDot(that: IVec): Int = zipMap(that, Int::times).sum()
@JvmName("intVecDot")
fun IVec2.vecDot(that: IVec2): Int = first * that.first + second * that.second
@JvmName("intVecDot")
fun IVec3.vecDot(that: IVec3): Int = first * that.first + second * that.second + third * that.third

@JvmName("longVecDot")
fun LVec.vecDot(that: LVec): Long = zipMap(that, Long::times).sum()
@JvmName("longVecDot")
fun LVec2.vecDot(that: LVec2): Long = first * that.first + second * that.second
@JvmName("longVecDot")
fun LVec3.vecDot(that: LVec3): Long = first * that.first + second * that.second + third * that.third

@JvmName("floatVecDot")
fun FVec.vecDot(that: FVec): Float = zipMap(that, Float::times).sum()
@JvmName("floatVecDot")
fun FVec2.vecDot(that: FVec2): Float = first * that.first + second * that.second
@JvmName("floatVecDot")
fun FVec3.vecDot(that: FVec3): Float = first * that.first + second * that.second + third * that.third

@JvmName("doubleVecDot")
fun DVec.vecDot(that: DVec): Double = zipMap(that, Double::times).sum()
@JvmName("doubleVecDot")
fun DVec2.vecDot(that: DVec2): Double = first * that.first + second * that.second
@JvmName("doubleVecDot")
fun DVec3.vecDot(that: DVec3): Double = first * that.first + second * that.second + third * that.third

@JvmName("bigIntVecDot")
fun BIVec.vecDot(that: BIVec): BigInteger = zipMap(that, BigInteger::times).sum()
@JvmName("bigIntVecDot")
fun BIVec2.vecDot(that: BIVec2): BigInteger = first * that.first + second * that.second
@JvmName("bigIntVecDot")
fun BIVec3.vecDot(that: BIVec3): BigInteger = first * that.first + second * that.second + third * that.third

@JvmName("bigDecVecDot")
fun BDVec.vecDot(that: BDVec): BigDecimal = zipMap(that, BigDecimal::times).sum()
@JvmName("bigDecVecDot")
fun BDVec2.vecDot(that: BDVec2): BigDecimal = first * that.first + second * that.second
@JvmName("bigDecVecDot")
fun BDVec3.vecDot(that: BDVec3): BigDecimal = first * that.first + second * that.second + third * that.third

/**
 * Calculates the cross product of this vector.
 */
@JvmName("intCross")
fun IVec3.cross(): IMat = listOf(listOf(0, -third, second), listOf(third, 0, -first), listOf(-second, first, 0))
@JvmName("longCross")
fun LVec3.cross(): LMat = listOf(listOf(0L, -third, second), listOf(third, 0L, -first), listOf(-second, first, 0L))
@JvmName("floatCross")
fun FVec3.cross(): FMat = listOf(listOf(0f, -third, second), listOf(third, 0f, -first), listOf(-second, first, 0f))
@JvmName("doubleCross")
fun DVec3.cross(): DMat = listOf(listOf(.0, -third, second), listOf(third, .0, -first), listOf(-second, first, .0))
@JvmName("bigIntCross")
fun BIVec3.cross(): BIMat = listOf(
    listOf(BigInteger.ZERO, -third, second),
    listOf(third, BigInteger.ZERO, -first),
    listOf(-second, first, BigInteger.ZERO)
)
@JvmName("bigDecCross")
fun BDVec3.cross(): BDMat = listOf(
    listOf(BigDecimal.ZERO, -third, second),
    listOf(third, BigDecimal.ZERO, -first),
    listOf(-second, first, BigDecimal.ZERO)
)

/**
 * Calculates the cross product of this vector with [that] vector.
 */
@JvmName("intCross")
fun IVec3.cross(that: IVec3): IVec = cross().matDot(that)
@JvmName("longCross")
fun LVec3.cross(that: LVec3): LVec = cross().matDot(that)
@JvmName("floatCross")
fun FVec3.cross(that: FVec3): FVec = cross().matDot(that)
@JvmName("doubleCross")
fun DVec3.cross(that: DVec3): DVec = cross().matDot(that)
@JvmName("bigIntCross")
fun BIVec3.cross(that: BIVec3): BIVec = cross().matDot(that)
@JvmName("bigDecCross")
fun BDVec3.cross(that: BDVec3): BDVec = cross().matDot(that)

/**
 * Returns the [norm]-distance between [this] and [that], calculated as `norm(this - that)`.
 */
@JvmName("intDistance")
fun IVec.distance(that: IVec): Int = distance(that, Iterable<Int>::norm1)
@JvmName("intDistance")
inline fun <T> IVec.distance(that: IVec, norm: (Iterable<Int>) -> T): T = norm(vecMinus(that))
@JvmName("intDistance")
fun IVec2.distance(that: IVec2): Int = distance(that, Pair<Int, Int>::norm1)
@JvmName("intDistance")
inline fun <T> IVec2.distance(that: IVec2, norm: (Pair<Int, Int>) -> T): T = norm(vecMinus(that))
@JvmName("intDistance")
fun IVec3.distance(that: IVec3): Int = distance(that, Triple<Int, Int, Int>::norm1)
@JvmName("intDistance")
inline fun <T> IVec3.distance(that: IVec3, norm: (Triple<Int, Int, Int>) -> T): T = norm(vecMinus(that))

@JvmName("longDistance")
fun LVec.distance(that: LVec): Long = distance(that, Iterable<Long>::norm1)
@JvmName("longDistance")
inline fun <T> LVec.distance(that: LVec, norm: (Iterable<Long>) -> T): T = norm(vecMinus(that))
@JvmName("longDistance")
fun LVec2.distance(that: LVec2): Long = distance(that, Pair<Long, Long>::norm1)
@JvmName("longDistance")
inline fun <T> LVec2.distance(that: LVec2, norm: (Pair<Long, Long>) -> T): T = norm(vecMinus(that))
@JvmName("longDistance")
fun LVec3.distance(that: LVec3): Long = distance(that, Triple<Long, Long, Long>::norm1)
@JvmName("longDistance")
inline fun <T> LVec3.distance(that: LVec3, norm: (Triple<Long, Long, Long>) -> T): T = norm(vecMinus(that))

@JvmName("floatDistance")
fun FVec.distance(that: FVec): Float = distance(that, Iterable<Float>::norm1)
@JvmName("floatDistance")
inline fun <T> FVec.distance(that: FVec, norm: (Iterable<Float>) -> T): T = norm(vecMinus(that))
@JvmName("floatDistance")
fun FVec2.distance(that: FVec2): Float = distance(that, Pair<Float, Float>::norm1)
@JvmName("floatDistance")
inline fun <T> FVec2.distance(that: FVec2, norm: (Pair<Float, Float>) -> T): T = norm(vecMinus(that))
@JvmName("floatDistance")
fun FVec3.distance(that: FVec3): Float = distance(that, Triple<Float, Float, Float>::norm1)
@JvmName("floatDistance")
inline fun <T> FVec3.distance(that: FVec3, norm: (Triple<Float, Float, Float>) -> T): T = norm(vecMinus(that))

@JvmName("doubleDistance")
fun DVec.distance(that: DVec): Double = distance(that, Iterable<Double>::norm1)
@JvmName("doubleDistance")
inline fun <T> DVec.distance(that: DVec, norm: (Iterable<Double>) -> T): T = norm(vecMinus(that))
@JvmName("doubleDistance")
fun DVec2.distance(that: DVec2): Double = distance(that, Pair<Double, Double>::norm1)
@JvmName("doubleDistance")
inline fun <T> DVec2.distance(that: DVec2, norm: (Pair<Double, Double>) -> T): T = norm(vecMinus(that))
@JvmName("doubleDistance")
fun DVec3.distance(that: DVec3): Double = distance(that, Triple<Double, Double, Double>::norm1)
@JvmName("doubleDistance")
inline fun <T> DVec3.distance(that: DVec3, norm: (Triple<Double, Double, Double>) -> T): T = norm(vecMinus(that))

@JvmName("bigIntDistance")
fun BIVec.distance(that: BIVec): BigInteger = distance(that, Iterable<BigInteger>::norm1)
@JvmName("bigIntDistance")
inline fun <T> BIVec.distance(that: BIVec, norm: (Iterable<BigInteger>) -> T): T = norm(vecMinus(that))
@JvmName("bigIntDistance")
fun BIVec2.distance(that: BIVec2): BigInteger = distance(that, Pair<BigInteger, BigInteger>::norm1)
@JvmName("bigIntDistance")
inline fun <T> BIVec2.distance(that: BIVec2, norm: (Pair<BigInteger, BigInteger>) -> T): T = norm(vecMinus(that))
@JvmName("bigIntDistance")
fun BIVec3.distance(that: BIVec3): BigInteger = distance(that, Triple<BigInteger, BigInteger, BigInteger>::norm1)
@JvmName("bigIntDistance")
inline fun <T> BIVec3.distance(that: BIVec3, norm: (Triple<BigInteger, BigInteger, BigInteger>) -> T): T = norm(vecMinus(that))

@JvmName("bigDecDistance")
fun BDVec.distance(that: BDVec): BigDecimal = distance(that, Iterable<BigDecimal>::norm1)
@JvmName("bigDecDistance")
inline fun <T> BDVec.distance(that: BDVec, norm: (Iterable<BigDecimal>) -> T): T = norm(vecMinus(that))
@JvmName("bigDecDistance")
fun BDVec2.distance(that: BDVec2): BigDecimal = distance(that, Pair<BigDecimal, BigDecimal>::norm1)
@JvmName("bigDecDistance")
inline fun <T> BDVec2.distance(that: BDVec2, norm: (Pair<BigDecimal, BigDecimal>) -> T): T = norm(vecMinus(that))
@JvmName("bigDecDistance")
fun BDVec3.distance(that: BDVec3): BigDecimal = distance(that, Triple<BigDecimal, BigDecimal, BigDecimal>::norm1)
@JvmName("bigDecDistance")
inline fun <T> BDVec3.distance(that: BDVec3, norm: (Triple<BigDecimal, BigDecimal, BigDecimal>) -> T): T = norm(vecMinus(that))


/**
 * A matrix.
 */
typealias Mat<T> = List<List<T>>
typealias MutMat<T> = MutableList<MutableList<T>>

/**
 * Creates a deep copy.
 */
@JvmName("matCopy")
fun <T> Mat<T>.copy(): Mat<T> = map(Vec<T>::copy)

/**
 * Creates a deep copy that is mutable.
 */
@JvmName("matMutCopy")
fun <T> Mat<T>.mutCopy(): MutMat<T> = MutableList(size) { get(it).mutCopy() }

/**
 * Concatenates each row of [that] to each row of [this].
 */
fun <T> Mat<T>.horzCat(that: Mat<T>): Mat<T> = zipMap(that, Vec<T>::cat)

/**
 * Places the rows of [that] below the rows of [this].
 */
fun <T> Mat<T>.vertCat(that: Mat<T>): Mat<T> = this + that

/**
 * Transposes this matrix.
 */
val <T> Mat<T>.T: Mat<T> @JvmName("matTranspose") get() = transpose()

/**
 * Creates a new [Mat] with the rows at the given indices replaced with the associated rows.
 */
private fun <T> Mat<T>.replaceRows(replacements: Map<Int, Vec<T>>): Mat<T> =
    mapIndexed { idx, oldRow -> replacements[idx] ?: oldRow.copy() }

/**
 * Swaps the given rows in-place.
 */
private fun <T> MutMat<T>.mutSwapRows(rowIdx1: Int, rowIdx2: Int) {
    val row1 = get(rowIdx1)
    set(rowIdx1, get(rowIdx2))
    set(rowIdx2, row1)
}

/**
 * Transforms all elements in-place.
 */
@JvmName("matTransform")
private inline fun <T> MutMat<T>.transform(transform: (MutVec<T>) -> Unit) = forEach(transform)

/**
 * Zips with [that] and transforms all elements in-place.
 */
@JvmName("matZipTransform")
private inline fun <T> MutMat<T>.zipTransform(that: Mat<T>, transform: MutVec<T>.(Vec<T>) -> Unit) =
    indices.forEach { transform(this[it], that[it]) }


/**
 * Typed matrices.
 */
typealias IMat = Mat<Int>
typealias IMutMat = MutMat<Int>
typealias LMat = Mat<Long>
typealias LMutMat = MutMat<Long>
typealias FMat = Mat<Float>
typealias FMutMat = MutMat<Float>
typealias DMat = Mat<Double>
typealias DMutMat = MutMat<Double>
typealias BIMat = Mat<BigInteger>
typealias BIMutMat = MutMat<BigInteger>
typealias BDMat = Mat<BigDecimal>
typealias BDMutMat = MutMat<BigDecimal>

/**
 * Negates all elements of the matrix.
 */
@JvmName("intMatNeg")
fun IMat.matNeg(): IMat = map(IVec::vecNeg)
@JvmName("longMatNeg")
fun LMat.matNeg(): LMat = map(LVec::vecNeg)
@JvmName("floatMatNeg")
fun FMat.matNeg(): FMat = map(FVec::vecNeg)
@JvmName("doubleMatNeg")
fun DMat.matNeg(): DMat = map(DVec::vecNeg)
@JvmName("bigIntMatNeg")
fun BIMat.matNeg(): BIMat = map(BIVec::vecNeg)
@JvmName("bigDecMatNeg")
fun BDMat.matNeg(): BDMat = map(BDVec::vecNeg)

/**
 * Negates all elements of the matrix in-place.
 */
@JvmName("intMutMatNeg")
fun IMutMat.mutMatNeg() = transform(IMutVec::mutVecNeg)
@JvmName("longMutMatNeg")
fun LMutMat.mutMatNeg() = transform(LMutVec::mutVecNeg)
@JvmName("floatMutMatNeg")
fun FMutMat.mutMatNeg() = transform(FMutVec::mutVecNeg)
@JvmName("doubleMutMatNeg")
fun DMutMat.mutMatNeg() = transform(DMutVec::mutVecNeg)
@JvmName("bigIntMutMatNeg")
fun BIMutMat.mutMatNeg() = transform(BIMutVec::mutVecNeg)
@JvmName("bigDecMutMatNeg")
fun BDMutMat.mutMatNeg() = transform(BDMutVec::mutVecNeg)

/**
 * Sums elements at identical indices.
 */
@JvmName("intMatPlus")
fun IMat.matPlus(that: IMat): IMat = zipMap(that, IVec::vecPlus)
@JvmName("longMatPlus")
fun LMat.matPlus(that: LMat): LMat = zipMap(that, LVec::vecPlus)
@JvmName("floatMatPlus")
fun FMat.matPlus(that: FMat): FMat = zipMap(that, FVec::vecPlus)
@JvmName("doubleMatPlus")
fun DMat.matPlus(that: DMat): DMat = zipMap(that, DVec::vecPlus)
@JvmName("bigIntMatPlus")
fun BIMat.matPlus(that: BIMat): BIMat = zipMap(that, BIVec::vecPlus)
@JvmName("bigDecMatPlus")
fun BDMat.matPlus(that: BDMat): BDMat = zipMap(that, BDVec::vecPlus)

/**
 * Sums elements at identical indices in-place.
 */
@JvmName("intMutMatPlus")
fun IMutMat.mutMatPlus(that: IMat) = zipTransform(that, IMutVec::mutVecPlus)
@JvmName("longMutMatPlus")
fun LMutMat.mutMatPlus(that: LMat) = zipTransform(that, LMutVec::mutVecPlus)
@JvmName("floatMutMatPlus")
fun FMutMat.mutMatPlus(that: FMat) = zipTransform(that, FMutVec::mutVecPlus)
@JvmName("doubleMutMatPlus")
fun DMutMat.mutMatPlus(that: DMat) = zipTransform(that, DMutVec::mutVecPlus)
@JvmName("bigIntMutMatPlus")
fun BIMutMat.mutMatPlus(that: BIMat) = zipTransform(that, BIMutVec::mutVecPlus)
@JvmName("bigDecMutMatPlus")
fun BDMutMat.mutMatPlus(that: BDMat) = zipTransform(that, BDMutVec::mutVecPlus)

/**
 * Subtracts elements at identical indices.
 */
@JvmName("intMatMinus")
fun IMat.matMinus(that: IMat): IMat = matPlus(that.matNeg())
@JvmName("longMatMinus")
fun LMat.matMinus(that: LMat): LMat = matPlus(that.matNeg())
@JvmName("floatMatMinus")
fun FMat.matMinus(that: FMat): FMat = matPlus(that.matNeg())
@JvmName("doubleMatMinus")
fun DMat.matMinus(that: DMat): DMat = matPlus(that.matNeg())
@JvmName("bigIntMatMinus")
fun BIMat.matMinus(that: BIMat): BIMat = matPlus(that.matNeg())
@JvmName("bigDecMatMinus")
fun BDMat.matMinus(that: BDMat): BDMat = matPlus(that.matNeg())

/**
 * Subtracts elements at identical indices in-place.
 */
@JvmName("intMutMatMinus")
fun IMutMat.mutMatMinus(that: IMat) = zipTransform(that, IMutVec::mutVecMinus)
@JvmName("longMutMatMinus")
fun LMutMat.mutMatMinus(that: LMat) = zipTransform(that, LMutVec::mutVecMinus)
@JvmName("floatMutMatMinus")
fun FMutMat.mutMatMinus(that: FMat) = zipTransform(that, FMutVec::mutVecMinus)
@JvmName("doubleMutMatMinus")
fun DMutMat.mutMatMinus(that: DMat) = zipTransform(that, DMutVec::mutVecMinus)
@JvmName("bigIntMutMatMinus")
fun BIMutMat.mutMatMinus(that: BIMat) = zipTransform(that, BIMutVec::mutVecMinus)
@JvmName("bigDecMutMatMinus")
fun BDMutMat.mutMatMinus(that: BDMat) = zipTransform(that, BDMutVec::mutVecMinus)

/**
 * Calculates the dot product between [this] and [that].
 */
@JvmName("intMatDot")
fun IMat.matDot(that: IVec): IVec = map { it.vecDot(that) }
@JvmName("intMatDot")
fun IMat.matDot(that: IVec2): IVec = map { it.asVec2().vecDot(that) }
@JvmName("intMatDot")
fun IMat.matDot(that: IVec3): IVec = map { it.asVec3().vecDot(that) }

@JvmName("longMatDot")
fun LMat.matDot(that: LVec): LVec = map { it.vecDot(that) }
@JvmName("longMatDot")
fun LMat.matDot(that: LVec2): LVec = map { it.asVec2().vecDot(that) }
@JvmName("longMatDot")
fun LMat.matDot(that: LVec3): LVec = map { it.asVec3().vecDot(that) }

@JvmName("floatMatDot")
fun FMat.matDot(that: FVec): FVec = map { it.vecDot(that) }
@JvmName("floatMatDot")
fun FMat.matDot(that: FVec2): FVec = map { it.asVec2().vecDot(that) }
@JvmName("floatMatDot")
fun FMat.matDot(that: FVec3): FVec = map { it.asVec3().vecDot(that) }

@JvmName("doubleMatDot")
fun DMat.matDot(that: DVec): DVec = map { it.vecDot(that) }
@JvmName("doubleMatDot")
fun DMat.matDot(that: DVec2): DVec = map { it.asVec2().vecDot(that) }
@JvmName("doubleMatDot")
fun DMat.matDot(that: DVec3): DVec = map { it.asVec3().vecDot(that) }

@JvmName("bigIntMatDot")
fun BIMat.matDot(that: BIVec): BIVec = map { it.vecDot(that) }
@JvmName("bigIntMatDot")
fun BIMat.matDot(that: BIVec2): BIVec = map { it.asVec2().vecDot(that) }
@JvmName("bigIntMatDot")
fun BIMat.matDot(that: BIVec3): BIVec = map { it.asVec3().vecDot(that) }

@JvmName("bigDecMatDot")
fun BDMat.matDot(that: BDVec): BDVec = map { it.vecDot(that) }
@JvmName("bigDecMatDot")
fun BDMat.matDot(that: BDVec2): BDVec = map { it.asVec2().vecDot(that) }
@JvmName("bigDecMatDot")
fun BDMat.matDot(that: BDVec3): BDVec = map { it.asVec3().vecDot(that) }

/**
 * Divides each element in the [rowIdx]th row by [factor].
 */
@JvmName("intDivideRow")
fun IMat.divideRow(rowIdx: Int, factor: Int): IMat =
    replaceRows(mapOf(rowIdx to get(rowIdx).vecDivide(factor)))
@JvmName("longDivideRow")
fun LMat.divideRow(rowIdx: Int, factor: Long): LMat =
    replaceRows(mapOf(rowIdx to get(rowIdx).vecDivide(factor)))
@JvmName("floatDivideRow")
fun FMat.divideRow(rowIdx: Int, factor: Float): FMat =
    replaceRows(mapOf(rowIdx to get(rowIdx).vecDivide(factor)))
@JvmName("doubleDivideRow")
fun DMat.divideRow(rowIdx: Int, factor: Double): DMat =
    replaceRows(mapOf(rowIdx to get(rowIdx).vecDivide(factor)))
@JvmName("bigIntDivideRow")
fun BIMat.divideRow(rowIdx: Int, factor: BigInteger): BIMat =
    replaceRows(mapOf(rowIdx to get(rowIdx).vecDivide(factor)))
@JvmName("bigDecDivideRow")
fun BDMat.divideRow(rowIdx: Int, factor: BigDecimal): BDMat =
    replaceRows(mapOf(rowIdx to get(rowIdx).vecDivide(factor)))

/**
 * Divides each element in the [rowIdx]th row by [factor] in-place.
 */
@JvmName("intMutDivideRow")
fun IMutMat.mutDivideRow(rowIdx: Int, factor: Int) = get(rowIdx).mutVecDivide(factor)
@JvmName("longMutDivideRow")
fun LMutMat.mutDivideRow(rowIdx: Int, factor: Long) = get(rowIdx).mutVecDivide(factor)
@JvmName("floatMutDivideRow")
fun FMutMat.mutDivideRow(rowIdx: Int, factor: Float) = get(rowIdx).mutVecDivide(factor)
@JvmName("doubleMutDivideRow")
fun DMutMat.mutDivideRow(rowIdx: Int, factor: Double) = get(rowIdx).mutVecDivide(factor)
@JvmName("bigIntMutDivideRow")
fun BIMutMat.mutDivideRow(rowIdx: Int, factor: BigInteger) = get(rowIdx).mutVecDivide(factor)
@JvmName("bigDecMutDivideRow")
fun BDMutMat.mutDivideRow(rowIdx: Int, factor: BigDecimal) = get(rowIdx).mutVecDivide(factor)

/**
 * Adds [factor] multiples of [rowIdx2] to [rowIdx1].
 */
@JvmName("intAddRowMultiple")
fun IMat.addRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: Int): IMat =
    replaceRows(mapOf(rowIdx1 to get(rowIdx1).vecPlus(get(rowIdx2).vecTimes(factor))))
@JvmName("longAddRowMultiple")
fun LMat.addRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: Long): LMat =
    replaceRows(mapOf(rowIdx1 to get(rowIdx1).vecPlus(get(rowIdx2).vecTimes(factor))))
@JvmName("floatAddRowMultiple")
fun FMat.addRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: Float): FMat =
    replaceRows(mapOf(rowIdx1 to get(rowIdx1).vecPlus(get(rowIdx2).vecTimes(factor))))
@JvmName("doubleAddRowMultiple")
fun DMat.addRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: Double): DMat =
    replaceRows(mapOf(rowIdx1 to get(rowIdx1).vecPlus(get(rowIdx2).vecTimes(factor))))
@JvmName("bigIntAddRowMultiple")
fun BIMat.addRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: BigInteger): BIMat =
    replaceRows(mapOf(rowIdx1 to get(rowIdx1).vecPlus(get(rowIdx2).vecTimes(factor))))
@JvmName("bigDecAddRowMultiple")
fun BDMat.addRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: BigDecimal): BDMat =
    replaceRows(mapOf(rowIdx1 to get(rowIdx1).vecPlus(get(rowIdx2).vecTimes(factor))))

/**
 * Adds [factor] multiples of [rowIdx2] to [rowIdx1] in-place.
 */
@JvmName("intMutAddRowMultiple")
fun IMutMat.mutAddRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: Int) =
    get(rowIdx1).mutVecPlus(get(rowIdx2).vecTimes(factor))
@JvmName("longMutAddRowMultiple")
fun LMutMat.mutAddRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: Long) =
    get(rowIdx1).mutVecPlus(get(rowIdx2).vecTimes(factor))
@JvmName("floatMutAddRowMultiple")
fun FMutMat.mutAddRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: Float) =
    get(rowIdx1).mutVecPlus(get(rowIdx2).vecTimes(factor))
@JvmName("doubleMutAddRowMultiple")
fun DMutMat.mutAddRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: Double) =
    get(rowIdx1).mutVecPlus(get(rowIdx2).vecTimes(factor))
@JvmName("bigIntMutAddRowMultiple")
fun BIMutMat.mutAddRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: BigInteger) =
    get(rowIdx1).mutVecPlus(get(rowIdx2).vecTimes(factor))
@JvmName("bigDecMutAddRowMultiple")
fun BDMutMat.mutAddRowMultiple(rowIdx1: Int, rowIdx2: Int, factor: BigDecimal) =
    get(rowIdx1).mutVecPlus(get(rowIdx2).vecTimes(factor))


/**
 * Calculates the reduced row echelon form.
 */
private inline fun <T : Comparable<T>> Mat<T>.absRref(
    zero: T,
    abs: (T) -> T,
    neg: (T) -> T,
    mutAddRowMultiple: MutMat<T>.(Int, Int, T) -> Unit,
    mutDivideRow: MutMat<T>.(Int, T) -> Unit,
): Mat<T> {
    val output = this.mutCopy()
    val rowIndices = this.indices
    val colIndices = this[0].indices

    var pivotRow = 0
    var pivotCol = 0
    while (pivotRow in rowIndices && pivotCol in colIndices) {
        val candidate = rowIndices.drop(pivotRow).maxBy { abs(output[it][pivotCol]) }
        if (output[candidate][pivotCol].compareTo(zero) == 0) {
            pivotCol++
            continue
        }

        output.mutSwapRows(pivotRow, candidate)

        if (output[pivotRow][pivotCol].compareTo(zero) != 0)
            output.mutDivideRow(pivotRow, output[pivotRow][pivotCol])

        rowIndices.minus(pivotRow)
            .forEach { output.mutAddRowMultiple(it, pivotRow, neg(output[it][pivotCol])) }

        pivotRow++
        pivotCol++
    }

    return output
}

@JvmName("intRref")
fun IMat.rref(): IMat =
    absRref(0, ::abs, Int::unaryMinus, IMutMat::mutAddRowMultiple, IMutMat::mutDivideRow)
@JvmName("longRref")
fun LMat.rref(): LMat =
    absRref(0L, ::abs, Long::unaryMinus, LMutMat::mutAddRowMultiple, LMutMat::mutDivideRow)
@JvmName("floatRref")
fun FMat.rref(): FMat =
    absRref(0f, ::abs, Float::unaryMinus, FMutMat::mutAddRowMultiple, FMutMat::mutDivideRow)
@JvmName("doubleRref")
fun DMat.rref(): DMat =
    absRref(.0, ::abs, Double::unaryMinus, DMutMat::mutAddRowMultiple, DMutMat::mutDivideRow)
@JvmName("bigIntRref")
fun BIMat.rref(): BIMat =
    absRref(BigInteger.ZERO, BigInteger::abs, BigInteger::unaryMinus, BIMutMat::mutAddRowMultiple, BIMutMat::mutDivideRow)
@JvmName("bigDecRref")
fun BDMat.rref(): BDMat =
    absRref(BigDecimal.ZERO, BigDecimal::abs, BigDecimal::unaryMinus, BDMutMat::mutAddRowMultiple, BDMutMat::mutDivideRow)


/**
 * Specifies a row in a system of linear equations with named columns, consisting of (1) a mapping of variable names to
 * weights, and (2) the row's value in the final column.
 */
typealias RowSpec<T> = Pair<Map<String, T>, T>

/**
 * Expands several [RowSpec]s into a full matrix, and returns the key for converting column numbers back to column
 * names.
 */
private fun <T> Iterable<RowSpec<T>>.expand(zero: T): Pair<Mat<T>, Map<Int, String>> {
    val variables = flatMap { it.first.keys }.distinct()
    val colToVariable = variables.associateByIndex().neverNull()

    return Pair(
        map { (keyedValues, rowValue) ->
            List(variables.size + 1) { col ->
                if (col == variables.size) rowValue
                else keyedValues[colToVariable[col]] ?: zero
            }
        },
        colToVariable,
    )
}

/**
 * Solves the system of equations with named columns specified in [rowSpecs].
 *
 * [rowSpecs] consists of one entry per row, containing (1) a mapping from a named column to a value and (2) the row's
 * value. Column names that occur in multiple row specs are aligned automatically.
 *
 * For example, the row spec `Pair(mapOf("a" to 1, "b" to 3), 4)` corresponds to `listOf(1, 3, 4)` where the first
 * column is `"a"` and the second column is `"b"`.
 */
private fun <T : Comparable<T>> absLinearSolve(
    rowSpecs: Iterable<RowSpec<T>>,
    zero: T,
    divide: (T, T) -> T,
    rref: Mat<T>.() -> Mat<T>,
): Map<String, T> {
    val (matrix, colToLabel) = rowSpecs.expand(zero)
    return matrix.rref()
        .mapNotNull { row ->
            row.dropLast(1).indicesOf { it.compareTo(zero) != 0 }
                .singleOrNull()
                ?.let { colToLabel[it]!! to divide(row.last(), row[it]) }
        }
        .associate { it }
}

@JvmName("intLinearSolve")
fun linearSolve(rowSpecs: Iterable<Pair<Map<String, Int>, Int>>): Map<String, Int> =
    absLinearSolve(rowSpecs, 0, Int::div, IMat::rref)

@JvmName("longLinearSolve")
fun linearSolve(rowSpecs: Iterable<Pair<Map<String, Long>, Long>>): Map<String, Long> =
    absLinearSolve(rowSpecs, 0L, Long::div, LMat::rref)

@JvmName("floatLinearSolve")
fun linearSolve(rowSpecs: Iterable<Pair<Map<String, Float>, Float>>): Map<String, Float> =
    absLinearSolve(rowSpecs, 0f, Float::div, FMat::rref)

@JvmName("doubleLinearSolve")
fun linearSolve(rowSpecs: Iterable<Pair<Map<String, Double>, Double>>): Map<String, Double> =
    absLinearSolve(rowSpecs, .0, Double::div, DMat::rref)

@JvmName("bigIntLinearSolve")
fun linearSolve(rowSpecs: Iterable<Pair<Map<String, BigInteger>, BigInteger>>): Map<String, BigInteger> =
    absLinearSolve(rowSpecs, BigInteger.ZERO, BigInteger::div, BIMat::rref)

@JvmName("bigDecLinearSolve")
fun linearSolve(rowSpecs: Iterable<Pair<Map<String, BigDecimal>, BigDecimal>>): Map<String, BigDecimal> =
    absLinearSolve(rowSpecs, BigDecimal.ZERO, { a, b -> a.divide(b, MathContext.DECIMAL128) }, BDMat::rref)
