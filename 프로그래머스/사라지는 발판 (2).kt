package 프로그래머스

class DisappearingScaffoldSecond {
    private val dx = listOf(-1, 1, 0, 0)
    private val dy = listOf(0, 0, -1, 1)

    private fun moveA(board: Array<IntArray>, aloc: IntArray, bloc: IntArray): Pair<String, Int> {
        var isFinished = true

        for (idx in dx.indices) {
            val nx = aloc[0] + dx[idx]
            val ny = aloc[1] + dy[idx]

            if (!isInBoard(board, nx, ny)) continue

            isFinished = false
        }

        if (isFinished) return USER_B to 0
        if (board[aloc[0]][aloc[1]] == 0) return USER_B to 0

        board[aloc[0]][aloc[1]] = 0

        var canWin = false
        var minTurn = Int.MAX_VALUE
        var maxTurn = 0

        for (idx in dx.indices) {
            val nx = aloc[0] + dx[idx]
            val ny = aloc[1] + dy[idx]

            if (!isInBoard(board, nx, ny)) continue

            val (winner, turn) = moveB(board, intArrayOf(nx, ny), bloc)
            if (winner == USER_A) {
                canWin = true
                minTurn = minTurn.coerceAtMost(turn)
            } else if (!canWin) {
                maxTurn = maxTurn.coerceAtLeast(turn)
            }
        }

        board[aloc[0]][aloc[1]] = 1
        return if (canWin) USER_A to minTurn + 1 else USER_B to maxTurn + 1
    }

    private fun moveB(board: Array<IntArray>, aloc: IntArray, bloc: IntArray): Pair<String, Int> {
        var isFinished = true
        for (idx in dx.indices) {
            val nx = bloc[0] + dx[idx]
            val ny = bloc[1] + dy[idx]

            if (!isInBoard(board, nx, ny)) continue

            isFinished = false
        }

        if (isFinished) return USER_A to 0
        if (board[bloc[0]][bloc[1]] == 0) return USER_A to 0

        board[bloc[0]][bloc[1]] = 0

        var canWin = false
        var minTurn = Int.MAX_VALUE
        var maxTurn = 0

        for (idx in dx.indices) {
            val nx = bloc[0] + dx[idx]
            val ny = bloc[1] + dy[idx]

            if (!isInBoard(board, nx, ny)) continue

            val (winner, turn) = moveA(board, aloc, intArrayOf(nx, ny))
            if (winner == USER_B) {
                canWin = true
                minTurn = minTurn.coerceAtMost(turn)
            } else if (!canWin) {
                maxTurn = maxTurn.coerceAtLeast(turn)
            }
        }

        board[bloc[0]][bloc[1]] = 1
        return if (canWin) USER_B to minTurn + 1 else USER_A to maxTurn + 1
    }

    private fun isInBoard(board: Array<IntArray>, x: Int, y: Int): Boolean =
        x in board.indices && y in board[0].indices && board[x][y] == 1

    fun solution(board: Array<IntArray>, aloc: IntArray, bloc: IntArray): Int {
        return moveA(board, aloc, bloc).second
    }

    companion object {
        const val USER_A = "A"
        const val USER_B = "B"
    }
}