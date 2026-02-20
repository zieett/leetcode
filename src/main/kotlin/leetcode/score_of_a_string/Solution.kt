package leetcode.score_of_a_string

import kotlin.math.abs

//https://leetcode.com/problems/score-of-a-string/
class Solution {

    fun scoreOfString(s: String): Int {
        if (s.isEmpty()) return 0
        if (s.length == 1) return s[0].code
        var sum = 0
        for (i in 0 until s.length - 1) {
            sum += abs(s[i].code - s[i + 1].code)
        }
        return sum
    }
}