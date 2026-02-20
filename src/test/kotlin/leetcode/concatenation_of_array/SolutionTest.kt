package leetcode.concatenation_of_array

import leetcode.shared.Utils
import org.junit.jupiter.api.Assertions.assertArrayEquals
import org.junit.jupiter.api.Test

class SolutionTest {

    companion object {
        private val solution = Solution()
    }

    @Test
    fun testCase1() {
        val array = intArrayOf(2, 3, 1, 2, 3, 31, 5, 2)
        val expected = intArrayOf(2, 3, 1, 2, 3, 31, 5, 2, 2, 3, 1, 2, 3, 31, 5, 2)
        assertArrayEquals(expected, Utils.benchmark("test case 1 v1") { solution.getConcatenation(array) })
        assertArrayEquals(expected, Utils.benchmark("test case 1 v2") { solution.getConcatenationV2(array) })
    }

    @Test
    fun testCase2() {
        val array = intArrayOf()
        val expected = intArrayOf()
        assertArrayEquals(expected, Utils.benchmark("test case 2 v1") { solution.getConcatenation(array) })
        assertArrayEquals(expected, Utils.benchmark("test case 2 v2") { solution.getConcatenationV2(array) })
    }

    @Test
    fun testCase3() {
        val array = intArrayOf(1)
        val expected = intArrayOf(1, 1)
        assertArrayEquals(expected, Utils.benchmark("test case 3 v1") { solution.getConcatenation(array) })
        assertArrayEquals(expected, Utils.benchmark("test case 3 v2") { solution.getConcatenationV2(array) })
    }
}