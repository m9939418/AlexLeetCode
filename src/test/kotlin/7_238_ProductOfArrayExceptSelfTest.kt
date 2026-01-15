import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `7_238_ProductOfArrayExceptSelfTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val nums = intArrayOf(1, 2, 3, 4)
        val expected = listOf(24, 12, 8, 6)

        // When:
        val result = productExceptSelf2(nums).toList()

        // Then:
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val nums = intArrayOf(-1, 1, 0, -3, 3)
        val expected = listOf(0, 0, 9, 0, 0)

        // When:
        val result = productExceptSelf2(nums).toList()

        // Then:
        assertThat(result).isEqualTo(expected)
    }
}