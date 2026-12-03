package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day3Test : ChallengeTest(
    ::Day3,
    listOf(
        case(part = 1, sample = 1) to 1,
        case(part = 1, sample = 2) to 1,
        case(part = 1, sample = 3) to 1,
        case(part = 1, sample = 4) to 1,
        case(part = 1, sample = 5) to 2,
        case(part = 1, sample = 6) to 2,
        case(part = 1, sample = 7) to 2,
        case(part = 1, sample = 8) to 2,
        case(part = 1, sample = 9) to 5,
        case(part = 1, sample = 10) to 30,
        case(part = 2, sample = 1) to 1,
        case(part = 2, sample = 11) to 1,
        case(part = 2, sample = 12) to 1,
        case(part = 2, sample = 13) to 1,
        case(part = 2, sample = 14) to 6,
        case(part = 2, sample = 15) to 6,
        case(part = 2, sample = 16) to 5,
        case(part = 2, sample = 17) to 196,
        case(part = 1) to 405,
        case(part = 2) to 2433,
    )
)
