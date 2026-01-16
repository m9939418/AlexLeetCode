import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `16_1004_MaxConsecutiveOnesIIITest` {
    @Test
    fun `Example 1`() {
        // Given:
        val nums = intArrayOf(1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0)
        val k = 2
        val output = 6

        // When:
        val result = longestOnesBest(nums, k)

        // Then:
        assertThat(result).isEqualTo(output)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val nums = intArrayOf(0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1)
        val k = 3
        val output = 10

        // When:
        val result = longestOnesBest(nums, k)

        // Then:
        assertThat(result).isEqualTo(output)
    }
}