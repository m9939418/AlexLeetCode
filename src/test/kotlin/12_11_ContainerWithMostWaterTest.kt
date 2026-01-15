import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `12_11_ContainerWithMostWaterTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val height = intArrayOf(1, 8, 6, 2, 5, 4, 8, 3, 7)

        // When:
        val result = maxArea2(height)

        // Then:
        assertThat(result).isEqualTo(49)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val height = intArrayOf(1, 1)

        // When:
        val result = maxArea2(height)

        // Then:
        assertThat(result).isEqualTo(1)
    }
}