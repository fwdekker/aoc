package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day11Test : ChallengeTest(
    ::Day11,
    listOf(
        case(part = 1, sample = 1) to 3545L,
        case(part = 2, sample = 1) to 40,
        case(part = 1) to 14666648L,
        case(part = 2) to 242697312013440L,
    )
)
