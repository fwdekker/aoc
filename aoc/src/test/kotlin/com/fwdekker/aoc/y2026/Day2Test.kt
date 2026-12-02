package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day2Test : ChallengeTest(
    ::Day2,
    listOf(
        case(part = 1, sample = 1) to 16,
        case(part = 1, sample = 2) to 11,
        case(part = 1, sample = 3) to 30,
        case(part = 1, sample = 4) to 35,
        case(part = 2, sample = 5) to 32,
        case(part = 2, sample = 6) to 33,
        case(part = 2, sample = 7) to 55,
        case(part = 2, sample = 8) to 103,
        case(part = 1) to 3564,
        case(part = 2) to 5713,
    )
)
