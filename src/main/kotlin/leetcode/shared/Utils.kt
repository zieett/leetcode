package leetcode.shared

import kotlin.system.measureNanoTime

class Utils {

    companion object {

        /**
         * Measuring time a function run in ms
         * @param label: A label of function to benchmark
         * @param block: A function to benchmark
         *
         * @return: a result of a benchmark's function
         */
        fun <T> benchmark(label: String, block: () -> T): T {
            val time = measureNanoTime { block() }
            println("$label: ${time / 1_000_000.0}ms")
            return block()
        }
    }
}