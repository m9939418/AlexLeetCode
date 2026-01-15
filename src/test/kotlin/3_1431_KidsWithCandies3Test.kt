import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `3_1431_KidsWithCandies3Test` {
    @Test
    fun `Example 1`() {
        // Given:
        val candies = intArrayOf(2, 3, 5, 1, 3)
        val extraCandies = 3
        val expected = listOf(true, true, true, false, true)

        // When:
        val result = kidsWithCandies3(candies, extraCandies).toList()

        // Then:
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val candies = intArrayOf(4, 2, 1, 1, 2)
        val extraCandies = 1
        val expected = listOf(true, false, false, false, false)

        // When:
        val result = kidsWithCandies3(candies, extraCandies).toList()

        // Then:
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `Example 3`() {
        // Given:
        val candies = intArrayOf(12, 1, 12)
        val extraCandies = 10
        val expected = listOf(true, false, true)

        // When:
        val result = kidsWithCandies3(candies, extraCandies).toList()

        // Then:
        assertThat(result).isEqualTo(expected)
    }
}