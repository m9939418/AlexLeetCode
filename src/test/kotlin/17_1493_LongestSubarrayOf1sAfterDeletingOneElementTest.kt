import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `17_1493_LongestSubarrayOf1sAfterDeletingOneElementTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val nums = intArrayOf(1, 1, 0, 1)
        val output = 3

        // When:
        val result = longestSubarray(nums)

        // Then:
        assertThat(result).isEqualTo(output)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val nums = intArrayOf(0, 1, 1, 1, 0, 1, 1, 0, 1)
        val output = 5

        // When:
        val result = longestSubarray(nums)

        // Then:
        assertThat(result).isEqualTo(output)
    }

    @Test
    fun `Example 3 - all ones must delete one`() {
        // Given:
        val nums = intArrayOf(1, 1, 1)
        val output = 2

        // When:
        val result = longestSubarray(nums)

        // Then:
        assertThat(result).isEqualTo(output)
    }

}