import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `9_443_StringCompressionTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val chars = charArrayOf('a', 'a', 'b', 'b', 'c', 'c', 'c')

        // When:
        val newLength = compress(chars)
        val result = chars.copyOfRange(0, newLength).concatToString()

        // Then:
        assertThat(newLength).isEqualTo(6)
        assertThat(result).isEqualTo("a2b2c3")
    }

    @Test
    fun `Example 2`() {
        // Given:
        val chars = charArrayOf('a')

        // When:
        val newLength = compress(chars)
        val result = chars.copyOfRange(0, newLength).concatToString()

        // Then:
        assertThat(newLength).isEqualTo(1)
        assertThat(result).isEqualTo("a")
    }

    @Test
    fun `Example 3`() {
        // Given:
        val chars = charArrayOf(
            'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b'
        )

        // When:
        val newLength = compress(chars)
        val result = chars.copyOfRange(0, newLength).concatToString()

        // Then:
        assertThat(newLength).isEqualTo(4)
        assertThat(result).isEqualTo("ab12")
    }

}