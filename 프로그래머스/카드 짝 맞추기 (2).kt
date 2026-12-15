package 프로그래머스

class PairMatching {
    private val dr = listOf(1, -1, 0, 0)
    private val dc = listOf(0, 0, -1, 1)
    private val pairs = mutableMapOf<Int, MutableList<Node>>()

    fun solution(board: Array<IntArray>, r: Int, c: Int): Int {
        setPairs(board)

        return dfs(board, r, c, mutableSetOf())
    }

    private fun dfs(board: Array<IntArray>, sr: Int, sc: Int, used: MutableSet<Int>): Int {
        if (used.size == pairs.keys.size) return 0
        var best = INF

        for ((card, pair) in pairs) {
            if (card in used) continue

            val (x, y) = pair

            val sToX = bfs(board, sr, sc, x.r, x.c)
            val xToY = bfs(board, x.r, x.c, y.r, y.c)

            val sToY = bfs(board, sr, sc, y.r, y.c)
            val yToX = xToY

            board[x.r][x.c] = NON_EXIST
            board[y.r][y.c] = NON_EXIST
            used.add(card)

            best = minOf(
                best, sToX + xToY + dfs(board, y.r, y.c, used) + 2,
                sToY + yToX + dfs(board, x.r, x.c, used) + 2
            )

            used.remove(card)
            board[x.r][x.c] = card
            board[y.r][y.c] = card
        }

        return best
    }

    private fun bfs(board: Array<IntArray>, sr: Int, sc: Int, tr: Int, tc: Int): Int {
        if (sr == tr && sc == tc) return 0

        val deque = ArrayDeque<List<Int>>()
        val visited = Array(board.size) { BooleanArray(board[0].size) }
        deque.add(listOf(sr, sc, 0))
        visited[sr][sc] = true

        while (deque.isNotEmpty()) {
            val (r, c, cnt) = deque.removeFirst()

            for (i in dr.indices) {
                val nr = r + dr[i]
                val nc = c + dc[i]

                if (isAvailable(board, visited, nr, nc)) {
                    if (nr == tr && nc == tc) return cnt + 1

                    visited[nr][nc] = true
                    deque.add(listOf(nr, nc, cnt + 1))
                }

                var nnr = r
                var nnc = c

                while (true) {
                    val a = nnr + dr[i]
                    val b = nnc + dc[i]
                    if (a !in board.indices || b !in board[0].indices) break

                    nnr = a
                    nnc = b
                    if (board[nnr][nnc] != NON_EXIST) break
                }

                if (isAvailable(board, visited, nnr, nnc)) {
                    if (nnr == tr && nnc == tc) return cnt + 1

                    visited[nnr][nnc] = true
                    deque.add(listOf(nnr, nnc, cnt + 1))
                }
            }
        }

        return NOT_FOUND
    }

    private fun isAvailable(board: Array<IntArray>, visited: Array<BooleanArray>, r: Int, c: Int): Boolean =
        r in board.indices && c in board[0].indices && !visited[r][c]

    private fun setPairs(board: Array<IntArray>) {
        for (i in board.indices) {
            for (j in board[i].indices) {
                val num = board[i][j]
                if (num != NON_EXIST) {
                    if (pairs.contains(num)) {
                        pairs[num]!!.add(Node(i, j))
                    } else {
                        pairs[num] = mutableListOf(Node(i, j))
                    }
                }
            }
        }
    }

    data class Node(
        val r: Int,
        val c: Int
    )

    companion object {
        const val NON_EXIST = 0
        const val NOT_FOUND = -1
        const val INF = Int.MAX_VALUE
    }
}