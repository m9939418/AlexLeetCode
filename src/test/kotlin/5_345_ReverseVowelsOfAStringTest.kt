import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `5_345_ReverseVowelsOfAStringTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val input = "IceCreAm"
        val expected = "AceCreIm"

        // When:
        val result = reverseVowels2(input)

        // Then:
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val input = "leetcode"
        val expected = "leotcede"

        // When:
        val result = reverseVowels2(input)

        // Then:
        assertThat(result).isEqualTo(expected)
    }
}