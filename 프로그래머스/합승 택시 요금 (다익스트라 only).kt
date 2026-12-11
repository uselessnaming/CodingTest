package 프로그래머스

import java.util.PriorityQueue

class SharedTaxiFeeOnlyDijkstra {
    fun solution(n: Int, s: Int, a: Int, b: Int, fares: Array<IntArray>): Int {
        val graph = Array(n + 1) { mutableListOf<Edge>() }

        for ((u, v, w) in fares) {
            graph[u].add(Edge(v, w))
            graph[v].add(Edge(u, w))
        }

        val fromS = dijkstra(graph, n, s)
        val fromA = dijkstra(graph, n, a)
        val fromB = dijkstra(graph, n, b)

        var answer = INF

        for (k in 1..n) {
            if (fromS[k] == INF || fromA[k] == INF || fromB[k] == INF) continue
            answer = minOf(answer, fromS[k] + fromA[k] + fromB[k])
        }

        return answer
    }

    private fun dijkstra(graph: Array<MutableList<Edge>>, n: Int, start: Int): IntArray {
        val dist = IntArray(n + 1) { INF }
        dist[start] = 0
        val pq = PriorityQueue<Edge>(compareBy { it.cost })
        pq.add(Edge(start, 0))

        while(pq.isNotEmpty()) {
            val (node, cost) = pq.poll()
            if (cost > dist[node]) continue
            for ((next, w) in graph[node]) {
                if (cost + w < dist[next]) {
                    dist[next] = cost + w
                    pq.add(Edge(next, dist[next]))
                }
            }
        }

        return dist
    }

    data class Edge(
        val to: Int,
        val cost: Int
    )

    companion object {
        const val INF = 20_000_001
    }
}