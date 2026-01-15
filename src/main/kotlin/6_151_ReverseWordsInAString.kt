/**
 * 151. Reverse Words in a String
 *
 * Example 1:
 *
 * Input: s = "the sky is blue"
 * Output: "blue is sky the"
 * Example 2:
 *
 * Input: s = "  hello world  "
 * Output: "world hello"
 * Explanation: Your reversed string should not contain leading or trailing spaces.
 * Example 3:
 *
 * Input: s = "a good   example"
 * Output: "example good a"
 * Explanation: You need to reduce multiple spaces between two words to a single space in the reversed string.
 */


/**
 * 19 ms
 */
fun reverseWords(s: String): String {
//    val space = ' '
//    val words = StringBuilder()
//    val stringArray = mutableListOf<String>()
//
//    for (ch in s) {
//        if (ch != space) {
//            words.append(ch)
//        } else {
//            if (words.isNotEmpty()) {
//                stringArray.add(words.toString())
//                words.clear()
//            }
//        }
//    }
//
//    if (words.isNotEmpty()) {
//        stringArray.add(words.toString())
//        words.clear()
//    }
//
//    println("[DEBUG] stringArray: ${stringArray.toString()}")
//
//    val resultWord = StringBuilder()
//    for (i in stringArray.count() - 1 downTo 0) {
//        resultWord.append(stringArray[i])
//
//        if (i <= resultWord.lastIndex) {
//            resultWord.append(space)
//        }
//    }
//
//    return resultWord.toString()

    return s.trim()
        .split(Regex("\\s+"))  // 一個或多個空白
        .reversed()
        .joinToString(" ")
}

/**
 * Runtime: 3 ms | Beats 100.00%
 * Memory: 42.37 MB | Beats 95.07%
 */
fun reverseWords2(s: String): String {
    // Phase 1：整串反轉
    val chars = s.toCharArray()
    reverse(chars, 0, chars.size - 1)

    // Phase 2：一邊掃描，一邊「整理 + 修正」
    var currentWordIndex = 0   // 寫入位置（新字串長度）
    var currentWordStartIndex = -1 // 當前單字在 a 中的起始 index

    for (i in 0 until chars.size) {
        // 遇到非空白（字母 / 數字）
        if (chars[i] != ' ') {
            if (currentWordStartIndex < 0) {
                currentWordStartIndex = currentWordIndex
            }

            chars[currentWordIndex] = chars[i]
            currentWordIndex++
        } else {
            // 遇到空白
            if (currentWordIndex > 0 && chars[currentWordIndex - 1] != ' ') {
                reverse(chars, currentWordStartIndex, currentWordIndex - 1)

                currentWordStartIndex = -1
                chars[currentWordIndex] = chars[i]
                currentWordIndex++
            }
        }
    }

    // Phase 2.5：處理「最後一個單字」
    if (currentWordStartIndex >= 0) {
        reverse(chars, currentWordStartIndex, currentWordIndex - 1)
    }

    // Phase 3：移除尾端空白
    if (currentWordIndex > 0 && chars[currentWordIndex - 1] == ' ') {
        currentWordIndex--
    }

    return String(chars, 0, currentWordIndex)
}

fun reverse(chars: CharArray, start: Int, end: Int) {
    var left = start
    var right = end

    while (left < right) {
        val temp = chars[left]

        chars[left] = chars[right]
        chars[right] = temp

        left++
        right--
    }
}