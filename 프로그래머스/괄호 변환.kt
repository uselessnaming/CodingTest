package 프로그래머스

class ExchangeBracket {
    fun solution(p: String): String {
        return dfs(p)
    }

    private fun dfs(p: String): String {
        if (p.isEmpty()) return p

        val pIdx = getIdx(p)
        val u = p.take(pIdx + 1)
        val v = p.substring(pIdx + 1, p.length)

        var depth = 0
        for (ch in u) {
            if (ch == OPEN_BRACKET) {
                depth++
            } else {
                if (depth > 0) {
                    depth--
                } else {
                    depth++
                }
            }
        }

        return if (depth == 0) {
            u + dfs(v)
        } else {
            val nv = OPEN_BRACKET + dfs(v) + CLOSE_BRACKET
            val nu = (if (u.length == 2) "" else u.substring(1, u.length - 1)).let {
                it.toMutableList().map{ ch ->
                    if (ch == CLOSE_BRACKET) OPEN_BRACKET else CLOSE_BRACKET
                }.joinToString("")
            }
            nv + nu
        }
    }

    private fun getIdx(p: String): Int {
        var openCnt = 0
        var closeCnt = 0

        for (idx in p.indices) {
            if (p[idx] == OPEN_BRACKET) {
                openCnt++
            } else {
                closeCnt++
            }
            if (openCnt == closeCnt) return idx
        }

        return -1
    }

    companion object {
        const val OPEN_BRACKET = '('
        const val CLOSE_BRACKET = ')'
    }
}