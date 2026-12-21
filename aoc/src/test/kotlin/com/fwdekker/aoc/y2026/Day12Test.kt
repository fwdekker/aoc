package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day12Test : ChallengeTest(
    ::Day12,
    listOf(
        case(part = 1, sample = 1) to 19472200L,
        case(part = 1) to 1006568162718594L,
    )
)
