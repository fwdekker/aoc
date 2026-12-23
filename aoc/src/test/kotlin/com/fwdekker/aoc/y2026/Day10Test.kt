package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day10Test : ChallengeTest(
    ::Day10,
    listOf(
        case(part = 1, sample = 1) to 48384L,
        case(part = 2, sample = 1) to 11424L,
        case(part = 1) to 37430231040L,
        case(part = 2) to 765478350L,
    )
)
