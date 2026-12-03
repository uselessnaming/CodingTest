package 프로그래머스

class ArrayRotation {
    private val answer = arrayListOf<Int>()
    private lateinit var board: Array<IntArray>

    fun solution(rows: Int, columns: Int, queries: Array<IntArray>): IntArray {
        initBoard(rows, columns)

        for ((r1, c1, r2, c2) in queries) {
            answer.add(rotate(r1, c1, r2, c2))
        }

        return answer.toIntArray()
    }

    private fun initBoard(rows: Int, columns: Int) {
        board = Array(rows + 1) { IntArray(columns + 1) }
        var cnt = 1

        for (r in 1..rows) {
            for (c in 1..columns) {
                board[r][c] = cnt
                cnt++
            }
        }
    }

    private fun rotate(r1: Int, c1: Int, r2: Int, c2: Int): Int {
        val moves = mutableSetOf<Int>()

        var tmp = board[r1][c1]
        moves.add(tmp)

        for (rIdx in r1 + 1..r2) {
            board[rIdx - 1][c1] = board[rIdx][c1]
            moves.add(board[rIdx][c1])
        }

        for (cIdx in c1 + 1..c2) {
            board[r2][cIdx - 1] = board[r2][cIdx]
            moves.add(board[r2][cIdx])
        }

        for (rIdx in r2 downTo r1 + 1) {
            board[rIdx][c2] = board[rIdx - 1][c2]
            moves.add(board[rIdx - 1][c2])
        }

        for (cIdx in c2 downTo c1 + 1) {
            board[r1][cIdx] = board[r1][cIdx - 1]
            moves.add(board[r1][cIdx - 1])
        }

        board[r1][c1 + 1] = tmp

        return moves.min()
    }
}