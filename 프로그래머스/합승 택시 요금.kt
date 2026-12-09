package 프로그래머스

class SharedTaxiFee {
    fun solution(n: Int, s: Int, a: Int, b: Int, fares: Array<IntArray>): Int {
        val dist = Array(n + 1) { IntArray(n + 1) { MAX } }

        for (i in 1..n) { dist[i][i] = 0 }
        for ((u, v, w) in fares) {
            dist[u][v] = w
            dist[v][u] = w
        }

        for (k in 1..n) {
            for (i in 1..n) {
                for (j in 1..n) {
                    dist[i][j] = minOf(dist[i][j], dist[i][k] + dist[k][j])
                }
            }
        }

        var answer = MAX

        for (i in 1..n) {
            answer = minOf(answer, dist[s][i] + dist[i][a] + dist[i][b])
        }

        return answer
    }

    companion object {
        const val MAX = 20_000_001
    }
}