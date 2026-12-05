package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day5Test : ChallengeTest(
    ::Day5,
    listOf(
        case(part = 1, sample = 1) to 4268L,
        case(part = 2, sample = 1) to 35332647L,
        case(part = 1) to 26904L,
        case(part = 2) to 43594368L,
    )
)
