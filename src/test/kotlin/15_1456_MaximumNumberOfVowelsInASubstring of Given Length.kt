import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `15_1456_MaximumNumberOfVowelsInASubstring of Given Length` {
    @Test
    fun `Example 1`() {
        // Given:
        val s = "abciiidef"
        val k = 3
        val output = 3

        // When:
        val result = maxVowels2(s, k)

        // Then:
        assertThat(result).isEqualTo(output)
    }

    @Test
    fun `Example 2`() {
        // Given:
        val s = "aeiou"
        val k = 2
        val output = 2

        // When:
        val result = maxVowels2(s, k)

        // Then:
        assertThat(result).isEqualTo(output)
    }

    @Test
    fun `Example 3`() {
        // Given:
        val s = "leetcode"
        val k = 3
        val output = 2

        // When:
        val result = maxVowels2(s, k)

        // Then:
        assertThat(result).isEqualTo(output)
    }
}