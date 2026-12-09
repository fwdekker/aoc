package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day9Test : ChallengeTest(
    ::Day9,
    listOf(
        case(part = 1, sample = 1) to 290_521L,
        case(part = 1, sample = 2) to 50_104L,
        case(part = 1, sample = 3) to 1_853_455L,
        case(part = 2, sample = 1) to 662_985L,
        case(part = 2, sample = 3) to 2_663_193L,
        case(part = 1) to 7_875_755_811L,
        case(part = 2) to -1L,
    )
)
