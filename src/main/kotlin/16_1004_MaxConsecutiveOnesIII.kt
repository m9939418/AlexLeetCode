/**
 * 1004. Max Consecutive Ones III
 *
 * Given a binary array nums and an integer k, return the maximum number of consecutive 1's in the array if you can flip at most k 0's.
 *
 *
 *
 * Example 1:
 *
 * Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
 * Output: 6
 * Explanation: [1,1,1,0,0,1,1,1,1,1,1]
 * Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
 * Example 2:
 *
 * Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
 * Output: 10
 * Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
 * Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
 *
 *
 * Constraints:
 *
 * 1 <= nums.length <= 105
 * nums[i] is either 0 or 1.
 * 0 <= k <= nums.length
 */


/**
 * Runtime: 4 ms | Beats 98.79%
 * Memory: 57.42 MB | Beats 73.68%
 *
 * Time: O(n)
 * Space: O(1)
 */
fun longestOnes(nums: IntArray, k: Int): Int {
    var left = 0
    var zeroCount = 0
    var maxLength = 0

    for (right in nums.indices) {
        if (nums[right] == 0) zeroCount++

        // 如果 0 超過 k，縮左邊
        while (zeroCount > k) {
            if (nums[left] == 0) zeroCount--
            left++
        }

        // 此時 [left..right] 一定合法
        maxLength = maxOf(maxLength, right - left + 1)
    }

    return maxLength
}

/**
 * Runtime: 3 ms | Beats 100%
 * Memory: 57.33 MB | Beats 76.19%
 *
 * Time: O(n)
 * Space: O(1)
 */
fun longestOnesBest(nums: IntArray, k: Int): Int {
    var k = k
    var left = 0

    for (right in 0..<nums.size) {
        if (nums[right] == 0) k--

        if (k < 0 && nums[left++] == 0) k++
    }

    return nums.size - left
}