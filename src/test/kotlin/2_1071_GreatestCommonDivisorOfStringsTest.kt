import com.google.common.truth.Truth.assertThat
import kotlin.test.Test

class `2_1071_GreatestCommonDivisorOfStringsTest` {

    @Test
    fun `Example 1 - equal length`() {
        // Given:
        val word1 = "abc"
        val word2 = "pqr"
        val expected = "apbqcr"

        // When:
        val result = mergeAlternately(word1, word2)

        // Then:
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `Example 2 - word2 is longer`() {
        // Given:
        val word1 = "ab"
        val word2 = "pqrs"
        val expected = "apbqrs"

        // When:
        val result = mergeAlternately(word1, word2)

        // Then:
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `Example 3 - word1 is longer`() {
        // Given:
        val word1 = "abcd"
        val word2 = "pq"
        val expected = "apbqcd"

        // When:
        val result = mergeAlternately(word1, word2)

        // Then:
        assertThat(result).isEqualTo(expected)
    }
}