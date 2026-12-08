package com.fwdekker.aoc.y2026

import com.fwdekker.std.ChallengeTest
import io.kotest.core.annotation.Tags


@Tags("2026")
object Day8Test : ChallengeTest(
    ::Day8,
    listOf(
        case(part = 1, sample = 1) to "dceacbed",
        case(part = 2, sample = 1) to "edebcaac",
        case(part = 1) to "kpthpshfkpscgfkp",
        case(part = 2) to "cgfkspthcgffhscg",
    )
)
