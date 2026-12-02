package 프로그래머스

class ArcheryCompetition {
    private lateinit var info: IntArray
    private val ryanScore = IntArray(MAX + 1)
    private var gap = 0
    private var answer = intArrayOf()

    fun solution(n: Int, info: IntArray): IntArray {
        this.info = info
        dfs(0, n)
        return if (answer.isEmpty()) intArrayOf(-1) else answer
    }

    private fun dfs(idx: Int, remain: Int) {
        if (idx == MAX) {
            ryanScore[idx] = remain
            evaluate()
            ryanScore[idx] = 0
            return
        }

        if (remain > info[idx]) {
            ryanScore[idx] = info[idx] + 1
            dfs(idx + 1, remain - ryanScore[idx])
            ryanScore[idx] = 0
        }

        dfs(idx + 1, remain)
    }

    private fun evaluate() {
        var apeach = 0
        var ryan = 0

        for (i in 0..MAX) {
            if (ryanScore[i] == 0 && info[i] == 0) continue
            if (ryanScore[i] > info[i]) ryan += MAX - i else apeach += MAX - i
        }

        val diff = ryan - apeach
        if (diff <= 0) return
        if (diff > gap || (diff == gap && isMoreLow(ryanScore, answer))) {
            answer = ryanScore.copyOf()
            gap = diff
        }
    }

    private fun isMoreLow(a: IntArray, b: IntArray): Boolean {
        for (i in MAX downTo 0) if (a[i] != b[i]) return a[i] > b[i]
        return false
    }

    companion object {
        const val MAX = 10
    }
}