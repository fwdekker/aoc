package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day4Test : ChallengeTest(
    ::Day4,
    listOf(
        case(part = 1, sample = 1) to 16,
        case(part = 1, sample = 2) to 3,
        case(part = 1, sample = 3) to 2,
        case(part = 1, sample = 4) to 5,
        case(part = 1, sample = 5) to 4,
        case(part = 1, sample = 6) to 1,
        case(part = 1, sample = 7) to 1,
        case(part = 2, sample = 8) to 16,
        case(part = 1) to 8064,
        case(part = 2) to 1640,
    )
)
