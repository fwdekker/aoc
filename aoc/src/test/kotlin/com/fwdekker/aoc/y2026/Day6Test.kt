package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day6Test : ChallengeTest(
    ::Day6,
    listOf(
        case(part = 1, sample = 1) to 6,
        case(part = 2, sample = 1) to -1,
        case(part = 1) to 538,
        case(part = 2) to -1,
    )
)
