package 프로그래머스

class MinimizeSalesDecline {
    fun solution(sales: IntArray, links: Array<IntArray>): Int {
        val n = sales.size
        val graph = Array(n + 1) { mutableListOf<Int>() }
        for ((parent, child) in links) graph[parent].add(child)

        val order = IntArray(n)
        var head = 0
        var tail = 0
        order[tail++] = OWNER

        while (head < tail) {
            val cur = order[head++]
            for (next in graph[cur]) order[tail++] = next
        }

        val dp = Array(n + 1) { IntArray(2) }
        for (i in n - 1 downTo 0) {
            val cur = order[i]
            dp[cur][ATTEND] = sales[cur - 1]

            if (graph[cur].isEmpty()) continue

            var hasAttend = false
            var needExtra = INF

            for (next in graph[cur]) {
                val best = minOf(dp[next][ABSORB], dp[next][ATTEND])
                dp[cur][ABSORB] += best
                dp[cur][ATTEND] += best

                if (dp[next][ATTEND] <= dp[next][ABSORB]) hasAttend = true

                needExtra = minOf(needExtra, dp[next][ATTEND] - dp[next][ABSORB])
            }

            if (!hasAttend) dp[cur][ABSORB] += needExtra
        }

        return minOf(dp[OWNER][ABSORB], dp[OWNER][ATTEND])
    }

    companion object {
        const val OWNER = 1
        const val INF = Int.MAX_VALUE

        const val ATTEND = 1
        const val ABSORB = 0
    }
}