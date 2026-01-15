import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `8_334_IncreasingTripletSubsequenceTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val nums = intArrayOf(1, 2, 3, 4, 5)

        // When:
        val result = increasingTriplet(nums)

        // Then:
        assertThat(result).isTrue()
    }

    @Test
    fun `Example 2`() {
        // Given:
        val nums = intArrayOf(5, 4, 3, 2, 1)

        // When:
        val result = increasingTriplet(nums)

        // Then:
        assertThat(result).isFalse()
    }

    @Test
    fun `Example 3`() {
        // Given:
        val nums = intArrayOf(2, 1, 5, 0, 4, 6)

        // When:
        val result = increasingTriplet(nums)

        // Then:
        assertThat(result).isTrue()
    }
}