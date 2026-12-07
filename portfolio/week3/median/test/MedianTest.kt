// COMP2850 Portfolio: Week 3
// Tests for median()

import io.kotest.core.spec.style.FreeSpec
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.floats.plusOrMinus

const val tolerance = 0.000001f

@Suppress("Unused")
class MedianTest : FreeSpec({

    // TEST 1: Checks that an empty list throws an exception.
    "Exception when size=0" {
        shouldThrow<IllegalArgumentException> {
            median(listOf())
        }
    }

    // TEST 2: Checks the median of an odd-sized list.
    "Median when size is odd" {
        median(listOf(2f, 4f, 6f)) shouldBe 4f
    }

    // TEST 3: Checks the median of an even-sized list.
    "Median when size is even" {
        median(listOf(2f, 4f, 6f, 8f)) shouldBe 5f
    }

    // TEST 4: Checks that the function sorts numbers before finding the median.
    "Median when numbers are unordered" {
        median(listOf(9f, 3f, 7f, 1f, 5f)) shouldBe 5f
    }

    // TEST 5: Checks that the median works with decimal numbers.
    "Median when numbers contain decimals" {
        median(listOf(1.5f, 2.5f, 3.5f)) shouldBe 2.5f
    }
})
