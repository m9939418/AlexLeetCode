/**
 * 345. Reverse Vowels of a String
 *
 * Given a string s, reverse only all the vowels in the string and return it.
 *
 * The vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in both lower and upper cases, more than once.
 *
 *
 *
 * Example 1:
 *
 * Input: s = "IceCreAm"
 *
 * Output: "AceCreIm"
 *
 * Explanation:
 *
 * The vowels in s are ['I', 'e', 'e', 'A']. On reversing the vowels, s becomes "AceCreIm".
 *
 * Example 2:
 *
 * Input: s = "leetcode"
 *
 * Output: "leotcede"
 *
 *
 *
 * Constraints:
 *
 * 1 <= s.length <= 3 * 105
 * s consist of printable ASCII characters.
 */


/**
 * 18 ms
 */
fun reverseVowels(s: String): String {

    /**
     * Input: s = "IceCreAm"
     * Output: "AceCreIm"
     */
    val chars = s.toCharArray()
    val vowels = setOf('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U')

    var l = 0
    var r = chars.lastIndex

    while (l < r) {
        while (l < r && chars[l] !in vowels) l++
        while (l < r && chars[r] !in vowels) r--

        // ⭐ 兩邊都是母音，交換
        val tmp = chars[l]
        chars[l] = chars[r]
        chars[r] = tmp

        l++
        r--
    }

    return String(chars)
}

/**
 * Runtime: 3 ms | Beats 99.08%
 * Memory: 46.44 MB | Beats 84.05%
 */
fun reverseVowels2(s: String): String {
    var left = 0
    var right = s.length - 1
    val chars = s.toCharArray()

    while (left < right) {
        while (left < right && !isVowel(chars[left])) left++
        while (left < right && !isVowel(chars[right])) right--

        // Swap
        if (left < right) {
            val tmp = chars[left]
            chars[left] = chars[right]
            chars[right] = tmp
            left++
            right--
        }
    }

    return String(chars)
}

private fun isVowel(c: Char): Boolean {
    return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
            c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U'
}