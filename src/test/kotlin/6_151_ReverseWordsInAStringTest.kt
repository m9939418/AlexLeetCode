import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `6_151_ReverseWordsInAStringTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val input = "the sky is blue"
        val expected = "blue is sky the"

        // When:
        val result = reverseWords2(input)

        // Then:
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val input = "  hello world  "
        val expected = "world hello"

        // When:
        val result = reverseWords2(input)

        // Then:
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `Example 3`() {
        // Given:
        val input = "a good   example"
        val expected = "example good a"

        // When:
        val result = reverseWords2(input)

        // Then:
        assertThat(result).isEqualTo(expected)
    }
}