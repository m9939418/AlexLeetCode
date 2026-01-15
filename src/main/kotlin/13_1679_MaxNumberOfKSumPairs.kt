/**
 * 1679. Max Number of K-Sum Pairs
 *
 * You are given an integer array nums and an integer k.
 *
 * In one operation, you can pick two numbers from the array whose sum equals k and remove them from the array.
 *
 * Return the maximum number of operations you can perform on the array.
 *
 *
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4], k = 5
 * Output: 2
 * Explanation: Starting with nums = [1,2,3,4]:
 * - Remove numbers 1 and 4, then nums = [2,3]
 * - Remove numbers 2 and 3, then nums = []
 * There are no more pairs that sum up to 5, hence a total of 2 operations.
 *
 *
 * Example 2:
 *
 * Input: nums = [3,1,3,4,3], k = 6
 * Output: 1
 * Explanation: Starting with nums = [3,1,3,4,3]:
 * - Remove the first two 3's, then nums = [1,4,3]
 * There are no more pairs that sum up to 6, hence a total of 1 operation.
 *
 *
 * Constraints:
 *
 * 1 <= nums.length <= 105
 * 1 <= nums[i] <= 109
 * 1 <= k <= 109
 */


/**
 * 360 ms
 */
fun maxOperations(nums: IntArray, k: Int): Int {
    val map = HashMap<Int, Int>()
    var output = 0

    for (num in nums) {
        val key = k - num
        val operation = map[key] ?: 0

        if (operation > 0) {
            output++

            if (operation == 1) {
                map.remove(key)
            } else {
                map[key] = operation - 1
            }
        } else {
            map[num] = (map[num] ?: 0) + 1
        }
    }

    return output
}

/**
 * Runtime: 352 ms | Beats 95.77%
 * Memory: 61.27 MB | Beats 47.89%
 */
fun maxOperations2(nums: IntArray, k: Int): Int {
    val map = mutableMapOf<Int, Int>()
    var output = 0

    for (i in 0..<nums.size) {
        val num = nums[i]
        
        if (num < k) {
            var operation = map[k - num] ?: 0

            if (operation == null || operation == 0) {
                val counter = map[num] ?: 0
                map[num] = counter + 1
            } else {
                output++
                map[k - num] = operation - 1
            }
        }
    }

    return output
}