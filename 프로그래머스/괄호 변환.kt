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

        val stack = mutableListOf<Char>()
        for (ch in u) {
            if (ch == OPEN_BRACKET) {
                stack.add(ch)
            } else {
                if (stack.isNotEmpty() && stack.last() == OPEN_BRACKET) {
                    stack.removeAt(stack.lastIndex)
                } else {
                    stack.add(ch)
                }
            }
        }

        return if (stack.isEmpty()) {
            u + dfs(v)
        } else {
            val nv = OPEN_BRACKET + dfs(v) + CLOSE_BRACKET
            val nu = (if (u.length == 2) "" else u.substring(1, u.length - 1)).let {
                it.toMutableList().map{
                    if (it == CLOSE_BRACKET) OPEN_BRACKET else CLOSE_BRACKET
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