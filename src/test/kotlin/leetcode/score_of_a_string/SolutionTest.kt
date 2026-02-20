package leetcode.score_of_a_string

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class SolutionTest {

    @Test
    fun testCase1() {
        val solution = Solution()
        assertEquals(13, solution.scoreOfString("hello"))
    }
}