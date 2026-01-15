/**
 * 238. Product of Array Except Self
 *
 *
 * Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].
 *
 * The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.
 *
 * You must write an algorithm that runs in O(n) time and without using the division operation.
 *
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4]
 * Output: [24,12,8,6]
 * Example 2:
 *
 * Input: nums = [-1,1,0,-3,3]
 * Output: [0,0,9,0,0]
 */


/**
 * 3 ms
 */
fun productExceptSelf(nums: IntArray): IntArray {
    val n = nums.size
    val answer = IntArray(n)

    // 1️⃣ prefix product
    answer[0] = 1
    for (i in 1 until n) {
        answer[i] = answer[i - 1] * nums[i - 1]
    }

    // 2️⃣ suffix product (用一個變數)
    var suffix = 1
    for (i in n - 1 downTo 0) {
        answer[i] *= suffix
        suffix *= nums[i]
    }

    return answer
}

/**
 * Runtime: 2 ms | Beats 99.28%
 * Memory: 61.27 MB | Beats 46.56%
 */
fun productExceptSelf2(nums: IntArray): IntArray {
    val n = nums.size
    val answer = IntArray(n)

    var prefix = 1
    for (i in 0..n - 1) {
        answer[i] = prefix
        prefix = prefix * nums[i]
    }

    var suffix = 1
    for (i in n - 1 downTo 0) {
        answer[i] = answer[i] * suffix
        suffix = suffix * nums[i]
    }

    return answer
}