import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `4_605_CanPlaceFlowersTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val flowerbed = intArrayOf(1, 0, 0, 0, 1)
        val n = 1
        val expected = true

        // When:
        val result = canPlaceFlowers2(flowerbed, n)

        // Then:
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val flowerbed = intArrayOf(1, 0, 0, 0, 1)
        val n = 2
        val expected = false

        // When:
        val result = canPlaceFlowers2(flowerbed, n)

        // Then:
        assertThat(result).isEqualTo(expected)
    }
}