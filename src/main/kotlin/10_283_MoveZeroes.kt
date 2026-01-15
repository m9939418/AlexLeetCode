/**
 * 283. Move Zeroes
 *
 * Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
 *
 * Note that you must do this in-place without making a copy of the array.
 *
 *
 *
 * Example 1:
 *
 * Input: nums = [0,1,0,3,12]
 * Output: [1,3,12,0,0]
 *
 * Example 2:
 *
 * Input: nums = [0]
 * Output: [0]
 */


/**
 * Runtime: 1 ms | Beats 100.00%
 * Memory: 49.06 MB | Beats 97.98%
 */
fun moveZeroes(nums: IntArray): Unit {
    var write = 0

    // 1️⃣ 把所有非 0 往前寫
    for( i in nums.indices) {
        if (nums[i] != 0) {
            nums[write] = nums[i]
            write++
        }
    }

    // 2️⃣ 後面補 0
    for (i in write until nums.size) {
        nums[i] = 0
    }
}