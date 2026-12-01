package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day1Test : ChallengeTest(
    ::Day1,
    listOf(
        case(part = 1, sample = 1) to 186276L,
        case(part = 2, sample = 1) to 193050L,
        case(part = 1) to 59343240L,
        case(part = 2) to 305154080L,
    )
)
