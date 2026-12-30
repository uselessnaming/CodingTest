package 프로그래머스

class FailRate {
    fun solution(N: Int, stages: IntArray): IntArray {
        val stuck = IntArray(N + 2)
        for (s in stages) stuck[s]++

        var reached = stages.size
        val rates = DoubleArray(N + 1)

        for (i in 1..N) {
            if (reached > 0) rates[i] = stuck[i].toDouble() / reached
            reached -= stuck[i]
        }

        return (1..N).sortedByDescending { rates[it] }.toIntArray()
    }
}