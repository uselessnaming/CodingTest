package 프로그래머스

class PairMatching {
    private val dr = listOf(0, 0, -1, 1)
    private val dc = listOf(1, -1, 0, 0)
    private val pairs = mutableMapOf<Int, MutableList<Pair<Int, Int>>>()

    fun solution(board: Array<IntArray>, r: Int, c: Int): Int {
        for (i in board.indices) {
            for (j in board[i].indices) {
                if (board[i][j] != NON_EXIST) {
                    val number = board[i][j]
                    if (!pairs.contains(number)) {
                        pairs[number] = mutableListOf(i to j)
                    } else {
                        pairs[number]!!.add(i to j)
                    }
                }
            }
        }

        return dfs(board, r, c, mutableSetOf())
    }

    private fun dfs(board: Array<IntArray>, r: Int, c: Int, used: MutableSet<Int>): Int {
        if (used.size == pairs.size) return 0
        var best = Int.MAX_VALUE

        for ((card, locs) in pairs) {
            if (card in used) continue

            val (loc1, loc2) = locs

            val toFirst = bfs(board, r, c, loc1.first, loc1.second)
            val toLast = bfs(board, loc1.first, loc1.second, loc2.first, loc2.second)

            val toLFirst = bfs(board, r, c, loc2.first, loc2.second)
            val toLLast = bfs(board, loc2.first, loc2.second, loc1.first, loc1.second)

            board[loc1.first][loc1.second] = NON_EXIST
            board[loc2.first][loc2.second] = NON_EXIST
            used.add(card)

            best = minOf(best, toFirst + toLast + dfs(board, loc2.first, loc2.second, used) + 2,
                        toLFirst + toLLast + dfs(board, loc1.first, loc1.second, used) + 2)

            used.remove(card)
            board[loc1.first][loc1.second] = card
            board[loc2.first][loc2.second] = card
        }

        return best
    }

    private fun bfs(board: Array<IntArray>, sr: Int, sc: Int, tr: Int, tc: Int): Int {
        if (sr == tr && sc == tc) return 0

        val visited = Array(board.size) { BooleanArray(board[0].size) }
        val deque = ArrayDeque<List<Int>>()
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

                var jr = r
                var jc = c
                while (true) {
                    val sr2 = jr + dr[i]
                    val sc2 = jc + dc[i]
                    if (!isIn(board, sr2, sc2)) break

                    jr = sr2
                    jc = sc2
                    if (board[jr][jc] != NON_EXIST) break
                }

                if (isAvailable(board, visited, jr, jc)) {
                    if (jr == tr && jc == tc) return cnt + 1
                    visited[jr][jc] = true
                    deque.add(listOf(jr, jc, cnt + 1))
                }
            }
        }

        return NOT_FOUND
    }

    private fun isAvailable(board: Array<IntArray>, visited: Array<BooleanArray>, r: Int, c: Int): Boolean
        = isIn(board, r, c) && !visited[r][c]

    private fun isIn(board: Array<IntArray>, r: Int, c: Int): Boolean =
        r in board.indices && c in board[0].indices

    companion object {
        const val NOT_FOUND = -1
        const val NON_EXIST = 0
    }
}