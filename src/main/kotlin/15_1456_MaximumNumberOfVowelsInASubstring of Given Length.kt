/**
 * 1456. Maximum Number of Vowels in a Substring of Given Length
 *
 * Given a string s and an integer k, return the maximum number of vowel letters in any substring of s with length k.
 *
 * Vowel letters in English are 'a', 'e', 'i', 'o', and 'u'.
 *
 *
 *
 * Example 1:
 *
 * Input: s = "abciiidef", k = 3
 * Output: 3
 * Explanation: The substring "iii" contains 3 vowel letters.
 * Example 2:
 *
 * Input: s = "aeiou", k = 2
 * Output: 2
 * Explanation: Any substring of length 2 contains 2 vowels.
 * Example 3:
 *
 * Input: s = "leetcode", k = 3
 * Output: 2
 * Explanation: "lee", "eet" and "ode" contain 2 vowels.
 *
 *
 * Constraints:
 *
 * 1 <= s.length <= 105
 * s consists of lowercase English letters.
 * 1 <= k <= s.length
 */


/**
 * Runtime: 17 ms | Beats 88.57%
 * Memory: 47.38 MB | Beats 66.67%
 *
 * Time: O(n)
 * Space: O(1)
 */
fun maxVowels(s: String, k: Int): Int {
    var vowelsNumber = 0

    // 1. 初始化第一個視窗
    for (i in 0 until k) {
        if (s[i].isVowel) vowelsNumber++
    }

    var maxVowelsNumber = vowelsNumber

    // 2. 開始滑動視窗
    for (i in k until s.length) {
        // 加右邊新進來的
        if (s[i].isVowel) vowelsNumber++

        // 減左邊滑出去的
        if (s[i - k].isVowel) vowelsNumber--

        if (vowelsNumber > maxVowelsNumber) maxVowelsNumber = vowelsNumber
    }

    return maxVowelsNumber
}

/**
 * Runtime: 10 ms | Beats 100.00%
 * Memory: 46.51 MB | Beats 79.52%
 *
 * Time: O(n)
 * Space: O(1)
 */
fun maxVowels2(s: String, k: Int): Int {
    val chars = s.toCharArray()
    var vowelsNumber = 0

    for (i in 0 until k) if (chars[i].isVowel) vowelsNumber++

    var maxVowelsNumber = vowelsNumber

    for (i in k until chars.size) {
        if (chars[i - k].isVowel) vowelsNumber--

        if (chars[i].isVowel) vowelsNumber++

        if (vowelsNumber > maxVowelsNumber) maxVowelsNumber = vowelsNumber
    }

    return maxVowelsNumber
}

private val Char.isVowel
    get() = this == 'a' || this == 'e' || this == 'i' || this == 'o' || this == 'u'