import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `13_1679_MaxNumberOfKSumPairsTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val nums = intArrayOf(1, 2, 3, 4)
        val k = 5

        // When:
        val result = maxOperations2(nums, k)

        // Then:
        assertThat(result).isEqualTo(2)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val nums = intArrayOf(3, 1, 3, 4, 3)
        val k = 6

        // When:
        val result = maxOperations2(nums, k)

        // Then:
        assertThat(result).isEqualTo(1)
    }
}