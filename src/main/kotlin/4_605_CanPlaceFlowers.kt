/**
 * 605. Can Place Flowers
 * https://leetcode.com/problems/can-place-flowers/
 *
 *
 * You have a long flowerbed in which some of the plots are planted, and some are not. However, flowers cannot be planted in adjacent plots.
 *
 * Given an integer array flowerbed containing 0's and 1's, where 0 means empty and 1 means not empty, and an integer n, return true if n new flowers can be planted in the flowerbed without violating the no-adjacent-flowers rule and false otherwise.
 *
 *
 *
 * Example 1:
 *
 * Input: flowerbed = [1,0,0,0,1], n = 1
 * Output: true
 *
 * Example 2:
 *
 * Input: flowerbed = [1,0,0,0,1], n = 2
 * Output: false
 *
 *
 * Constraints:
 *
 * 1 <= flowerbed.length <= 2 * 104
 * flowerbed[i] is 0 or 1.
 * There are no two adjacent flowers in flowerbed.
 * 0 <= n <= flowerbed.length
 */

fun canPlaceFlowers(flowerbed: IntArray, n: Int): Boolean {
    /**
     * Input: flowerbed = [1,0,0,0,1], n = 1
     * Output: true
     */
    var need = n
    var i = 0

    while (i < flowerbed.size) {
        if (flowerbed[i] == 0) {
            val leftEmpty = (i == 0) || flowerbed[i - 1] == 0
            val rightEmpty = (i == flowerbed.lastIndex) || flowerbed[i + 1] == 0

            if (leftEmpty && rightEmpty) {
                need--
                if (need == 0) return true
                i += 2
                continue
            }
        }
        i += 1
    }

    return need <= 0
}

/**
 *  * Runtime: 2 ms | Beats 66.42%
 *  * Memory: 48.84 MB | Beats 54.34%
 */
fun canPlaceFlowers2(flowerbed: IntArray, n: Int): Boolean {
    /**
     * Input: flowerbed = [1,0,0,0,1], n = 1
     * Output: true
     */
    var count = n
    var zeros = 1

    for (i in flowerbed) {
        if (zeros == 3) {
            count--
            zeros = 1
        }
        if (i == 0) {
            zeros++
        } else {
            zeros = 0
        }
    }

    count -= zeros / 2

    return count <= 0
}