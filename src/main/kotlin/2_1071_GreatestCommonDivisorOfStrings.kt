/**
 * 1071. Greatest Common Divisor of Strings
 *
 * For two strings s and t, we say "t divides s" if and only if s = t + t + t + ... + t + t (i.e., t is concatenated with itself one or more times).
 *
 * Given two strings str1 and str2, return the largest string x such that x divides both str1 and str2.
 *
 *
 *
 * Example 1:
 *
 * Input: str1 = "ABCABC", str2 = "ABC"
 *
 * Output: "ABC"
 *
 * Example 2:
 *
 * Input: str1 = "ABABAB", str2 = "ABAB"
 *
 * Output: "AB"
 *
 * Example 3:
 *
 * Input: str1 = "LEET", str2 = "CODE"
 *
 * Output: ""
 *
 * Example 4:
 *
 * Input: str1 = "AAAAAB", str2 = "AAA"
 *
 * Output: ""
 *
 *
 *
 * Constraints:
 *
 * 1 <= str1.length, str2.length <= 1000
 * str1 and str2 consist of English uppercase letters.
 */

class Solution {

    /**
     * Runtime: 0 ms | Beats 100%
     * Memory: 42.29 MB | Beats 64.25%
     */
    fun gcdOfStrings(str1: String, str2: String): String {
        // 如果不是同一個重複單位，直接無解
        if (str1 + str2 != str2 + str1) {
            return ""
        }

        // 最大共同重複單位長度
        val len = gcd(str1.length, str2.length)

        // 取前 len 個字元
        return str1.substring(0, len)
    }

    private fun gcd(a: Int, b: Int): Int {
        return if (b == 0) a else gcd(b, a % b)
    }
}
