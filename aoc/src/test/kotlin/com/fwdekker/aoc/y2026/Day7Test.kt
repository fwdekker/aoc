package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day7Test : ChallengeTest(
    ::Day7,
    listOf(
        case(part = 1, sample = 1) to (10185 to 13797),
        case(part = 1) to (18916 to 12073),
        case(part = 2) to (17483 to 13992),
    )
)
