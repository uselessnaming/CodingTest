package 프로그래머스

class MinimizeSalesDecline {
    private lateinit var graph: Array<MutableList<Int>>
    private lateinit var sales: IntArray
    private lateinit var dp: Array<IntArray>
    fun solution(sales: IntArray, links: Array<IntArray>): Int {
        this.sales = sales
        initGraph(links)
        dp = Array(sales.size + 1) { IntArray(2) }

        dfs(OWNER)

        return minOf(dp[OWNER][0], dp[OWNER][1])
    }

    private fun dfs(cur: Int) {
        dp[cur][1] = sales[cur - 1]

        if (graph[cur].isEmpty()) return

        var hasAttend = false
        var needExtra = INF

        for (next in graph[cur]) {
            dfs(next)

            dp[cur][1] += minOf(dp[next][0], dp[next][1])
            dp[cur][0] += minOf(dp[next][0], dp[next][1])

            if (dp[next][1] <= dp[next][0]) hasAttend = true

            needExtra = minOf(needExtra, dp[next][1] - dp[next][0])
        }

        if (!hasAttend) dp[cur][0] += needExtra
    }

    private fun initGraph(links: Array<IntArray>) {
        graph = Array(sales.size + 1) { mutableListOf() }
        for ((parent, child) in links) {
            graph[parent].add(child)
        }
    }

    companion object {
        const val OWNER = 1
        const val INF = Int.MAX_VALUE
    }
}