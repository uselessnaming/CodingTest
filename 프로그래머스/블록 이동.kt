package 프로그래머스

class BlockMoving {
    private val dr = listOf(1, -1, 0, 0)
    private val dc = listOf(0, 0, 1, -1)

    fun solution(board: Array<IntArray>): Int {
        val n = board.size
        val visited = Array(n) { Array(n) { BooleanArray(2) } }
        visited[0][0][HORIZONTAL] = true

        val queue = ArrayDeque<Drone>()
        queue.add(Drone(0, 0, HORIZONTAL))

        while(queue.isNotEmpty()) {
            val cur = queue.removeFirst()

            if (cur.dir == VERTICAL && cur.r == n - 2 && cur.c == n - 1) return cur.cnt
            else if (cur.dir == HORIZONTAL && cur.r == n - 1 && cur.c == n - 2) return cur.cnt

            for (i in 0 until 4) {
                val nr = cur.r + dr[i]
                val nc = cur.c + dc[i]

                if (!isAvailable(board, nr, nc, cur.dir)) continue
                if (visited[nr][nc][cur.dir]) continue

                visited[nr][nc][cur.dir] = true
                queue.add(Drone(nr, nc, cur.dir, cur.cnt + 1))
            }

            val rotates = rotate(board, visited, cur)
            for (rotate in rotates) {
                visited[rotate.r][rotate.c][rotate.dir] = true
                queue.add(rotate)
            }
        }

        return -1
    }

    private fun isAvailable(board: Array<IntArray>, r: Int, c: Int, dir: Int): Boolean {
        return if (dir == HORIZONTAL) {
            r in board.indices
                    && c in board.indices
                    && c + 1 in board.indices
                    && board[r][c] == EMPTY && board[r][c + 1] == EMPTY
        } else {
            r in board.indices
                    && r + 1 in board.indices
                    && c in board.indices
                    && board[r][c] == EMPTY && board[r + 1][c] == EMPTY
        }
    }

    private fun rotate(board: Array<IntArray>, visited: Array<Array<BooleanArray>>, drone: Drone): List<Drone> {
        val (r, c, dir, cnt) = drone
        val result = mutableListOf<Drone>()

        fun tryAdd(nr: Int, nc: Int, nd: Int) {
            if (!visited[nr][nc][nd]) result.add(Drone(nr, nc, nd, cnt + 1))
        }

        if (dir == HORIZONTAL) {
            if (isAvailable(board, r - 1, c, HORIZONTAL)) {
                tryAdd(r - 1, c, VERTICAL)
                tryAdd(r - 1, c + 1, VERTICAL)
            }
            if (isAvailable(board, r + 1, c, HORIZONTAL)) {
                tryAdd(r, c, VERTICAL)
                tryAdd(r, c + 1, VERTICAL)
            }
        } else {
            if (isAvailable(board, r, c + 1, VERTICAL)) {
                tryAdd(r, c, HORIZONTAL)
                tryAdd(r + 1, c, HORIZONTAL)
            }
            if (isAvailable(board, r, c - 1, VERTICAL)) {
                tryAdd(r, c - 1, HORIZONTAL)
                tryAdd(r + 1, c - 1, HORIZONTAL)
            }
        }

        return result
    }

    data class Drone(
        val r: Int,
        val c: Int,
        val dir: Int,
        val cnt: Int = 0
    )

    companion object {
        const val HORIZONTAL = 0
        const val VERTICAL = 1
        const val EMPTY = 0
    }
}