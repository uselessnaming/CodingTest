package 프로그래머스

class LockAndKeySecond {
    fun solution(key: Array<IntArray>, lock: Array<IntArray>): Boolean {
        val n = lock.size
        val m = key.size
        val holes = findLoc(lock, HOLE)
        val lockBumps = findLoc(lock, BUMP)
        var cur = findLoc(key, KEY)

        repeat(4) {
            for (dr in -(m - 1)..<n) {
                for (dc in -(m - 1)..<n) {
                    val moved = moveKey(cur, dr, dc)
                    if (isFit(moved, holes, lockBumps)) return true
                }
            }
            cur = rotateKey(cur, m)
        }

        return false
    }

    private fun findLoc(target: Array<IntArray>, value: Int): List<Node> {
        val result = mutableListOf<Node>()
        for (i in target.indices) {
            for (j in target[i].indices) {
                if (target[i][j] == value) result.add(Node(i, j))
            }
        }

        return result
    }

    private fun moveKey(origin: List<Node>, dr: Int, dc: Int): HashSet<Node>
            = origin.map { Node(it.r + dr, it.c + dc) }.toHashSet()

    private fun rotateKey(origin: List<Node>, n: Int): List<Node>
            = origin.map { Node(it.c, n - it.r - 1) }

    private fun isFit(key: HashSet<Node>, holes: List<Node>, bump: List<Node>)
            = holes.all { it in key } && bump.none { it in key }

    data class Node(
        val r: Int,
        val c: Int
    )

    companion object {
        const val KEY = 1
        const val HOLE = 0
        const val BUMP = 1
    }
}