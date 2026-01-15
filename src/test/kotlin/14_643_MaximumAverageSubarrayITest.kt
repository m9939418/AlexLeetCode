import com.google.common.truth.Truth.assertThat
import kotlin.test.Test

class `14_643_MaximumAverageSubarrayITest` {
    @Test
    fun `Example 1`() {
        // Given:
        val nums = intArrayOf(1, 12, -5, -6, 50, 3)
        val k = 4
        val expected = 12.75

        // When:
        val result = findMaxAverage2(nums, k)

        // Then:
        assertThat(result).isWithin(1e-5).of(expected)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val nums = intArrayOf(5)
        val k = 1
        val expected = 5.0

        // When:
        val result = findMaxAverage2(nums, k)

        // Then:
        assertThat(result).isWithin(1e-5).of(expected)
    }
}