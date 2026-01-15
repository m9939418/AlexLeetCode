import kotlin.math.max
import kotlin.math.min

/**
 * 11. Container With Most Water
 *
 * You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the ith line are (i, 0) and (i, height[i]).
 *
 * Find two lines that together with the x-axis form a container, such that the container contains the most water.
 *
 * Return the maximum amount of water a container can store.
 *
 * Notice that you may not slant the container.
 *
 *
 *
 * Example 1:
 *
 * Input: height = [1,8,6,2,5,4,8,3,7]
 * Output: 49
 * Explanation: The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.
 * Example 2:
 *
 * Input: height = [1,1]
 * Output: 1
 *
 *
 * Constraints:
 *
 * n == height.length
 * 2 <= n <= 105
 * 0 <= height[i] <= 104
 */

/**
 * 16 ms
 */
fun maxArea(height: IntArray): Int {
    var left = 0
    var right = height.lastIndex
    var maxArea = 0

    while (left < right) {
        val minHeight = min(height[left], height[right])
        val width = right - left
        maxArea = maxOf(maxArea, minHeight * width)

        if (height[left] < height[right]) {
            left++
        } else {
            right--
        }
    }

    return maxArea
}

/**
 * Runtime: 3 ms | Beats 99.40%
 * Memory: 59.75 MB | Beats 79.32%
 */
fun maxArea2(height: IntArray): Int {
    var left = 0
    var right = height.size - 1
    var maxArea = -1

    while (left < right) {
        val width = right - left
        val minHeight = min(height[left], height[right])
        val area = width * minHeight
        maxArea = max(maxArea, area)

        while (left < right && height[left] <= minHeight) left++
        while (left < right && height[right] <= minHeight) right--
    }

    return maxArea
}