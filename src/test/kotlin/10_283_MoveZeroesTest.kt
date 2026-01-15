import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `10_283_MoveZeroesTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val nums = intArrayOf(0, 1, 0, 3, 12)
        val expected = listOf(1, 3, 12, 0, 0)

        // When:
        moveZeroes(nums)

        // Then:
        assertThat(nums.toList()).isEqualTo(expected)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val nums = intArrayOf(0)
        val expected = listOf(0)

        // When:
        moveZeroes(nums)

        // Then:
        assertThat(nums.toList()).isEqualTo(expected)
    }
}