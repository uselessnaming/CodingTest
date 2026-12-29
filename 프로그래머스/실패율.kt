package 프로그래머스

class FailRate {
    fun solution(N: Int, stages: IntArray): IntArray {
        val answer = mutableListOf<Pair<Int, Double>>()

        for (i in 0 until N) {
            val size = stages.count{ it >= i + 1 }
            val cnt = stages.count{ it == i + 1 }
            val percent = if (cnt == 0 || size == 0) 0.toDouble() else cnt.toDouble() / size
            answer.add((i + 1) to percent)
        }

        return answer.sortedWith(
            compareByDescending<Pair<Int, Double>>{it.second}
                .thenBy {it.first}
        ).map{ it.first }.toIntArray()
    }
}