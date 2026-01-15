import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

class `11_392_IsSubsequenceTest` {
    @Test
    fun `Example 1`() {
        // Given:
        val s = "abc"
        val t = "ahbgdc"

        // When:
        val result = isSubsequence2(s, t)

        // Then:
        assertThat(result).isTrue()
    }

    @Test
    fun `Example 2`() {
        // Given:
        val s = "axc"
        val t = "ahbgdc"

        // When:
        val result = isSubsequence2(s, t)

        // Then:
        assertThat(result).isFalse()
    }
}