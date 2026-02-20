package leetcode.concatenation_of_array

//https://leetcode.com/problems/concatenation-of-array
class Solution {
    fun getConcatenation(nums: IntArray): IntArray {
        val clone = nums.clone()
        val result = nums.toMutableList()
        result.addAll(clone.toList())
        return result.toIntArray()
    }

    fun getConcatenationV2(nums: IntArray): IntArray {
        val result = IntArray(nums.size * 2)
        nums.forEachIndexed { index, i ->
            result[index] = i
            result[index + nums.size] = i
        }
        return result
    }
}
