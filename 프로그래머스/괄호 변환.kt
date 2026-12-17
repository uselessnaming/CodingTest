package 프로그래머스

class ExchangeBracket {
    fun solution(p: String): String {
        return convert(p)
    }

    private fun convert(p: String): String {
        if (p.isEmpty()) return p

        val pIdx = splitIdx(p)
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
            u + convert(v)
        } else {
            val nv = OPEN_BRACKET + convert(v) + CLOSE_BRACKET
            val nu = (if (u.length == 2) "" else u.substring(1, u.length - 1)).let {
                it.toMutableList().map{ ch ->
                    if (ch == CLOSE_BRACKET) OPEN_BRACKET else CLOSE_BRACKET
                }.joinToString("")
            }
            nv + nu
        }
    }

    private fun splitIdx(p: String): Int {
        var balance = 0

        for (idx in p.indices) {
            if (p[idx] == OPEN_BRACKET) {
                balance++
            } else {
                balance--
            }
            if (balance == 0) return idx
        }

        return -1
    }

    companion object {
        const val OPEN_BRACKET = '('
        const val CLOSE_BRACKET = ')'
    }
}