/**
 * 14. 643. Maximum Average Subarray I
 *
 * You are given an integer array nums consisting of n elements, and an integer k.
 *
 * Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. Any answer with a calculation error less than 10-5 will be accepted.
 *
 *
 *
 * Example 1:
 * Input: nums = [1,12,-5,-6,50,3], k = 4
 * Output: 12.75000
 * Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
 *
 * Example 2:
 * Input: nums = [5], k = 1
 * Output: 5.00000
 *
 *
 * Constraints:
 * n == nums.length
 * 1 <= k <= n <= 105
 * -104 <= nums[i] <= 104
 */

fun findMaxAverage(nums: IntArray, k: Int): Double {
    var windowSum = 0

    // 1. 先算第一個視窗
    for (i in 0 until k) {
        windowSum += nums[i]
    }

    var maxSum = windowSum

    // 2. 開始滑動視窗
    for (i in k until nums.size) {
        windowSum += nums[i]        // 加右邊新進來的
        windowSum -= nums[i - k]    // 減左邊滑出去的

        maxSum = maxOf(maxSum, windowSum)
    }

    return maxSum.toDouble() / k
}

/**
 * Runtime: 3 ms | Beats 99.55%
 * Memory: 61.24 MB | Beats 78.20%
 */
fun findMaxAverage2(nums: IntArray, k: Int): Double {
    var windowSum = 0L
    var maxSum = 0L

    for (i in 0 until k) {
        windowSum += nums[i]
    }
    maxSum = windowSum

    for (i in k until nums.size) {
        windowSum += nums[i] - nums[i - k]

        if (windowSum > maxSum) {
            maxSum = windowSum
        }
    }

    return maxSum.toDouble() / k
}