package 프로그래머스

class ArcheryCompetition {
    private lateinit var info: IntArray
    private val score = (MAX downTo MIN).toList()
    private var gap = 0
    private var answer = intArrayOf()

    fun solution(n: Int, info: IntArray): IntArray {
        this.info = info
        dfs(n, IntArray(MAX + 1), BooleanArray(MAX + 1))
        return if (answer.isEmpty()) intArrayOf(-1) else answer
    }

    private fun dfs(remain: Int, ryanScore: IntArray, used: BooleanArray) {
        if (remain <= 0) {
            var apeach = 0
            var ryan = 0

            for (i in info.indices) {
                if (ryanScore[i] == MIN && info[i] == MIN) continue
                if (ryanScore[i] > info[i]) ryan += score[i]
                else apeach += score[i]
            }

            if (ryan > apeach) {
                val diff = ryan - apeach
                if (diff > gap || (diff == gap && isMoreLow(ryanScore, answer))) {
                    answer = ryanScore
                    gap = ryan - apeach
                }
            }

            return
        }

        for (i in info.indices) {
            if (used[i]) continue
            used[i] = true

            var arrow = remain
            val r = ryanScore.copyOf()

            if (arrow > info[i]) {
                arrow -= info[i] + 1
                r[i] += info[i] + 1
            }

            if (i == info.lastIndex) {
                r[i] += arrow
                arrow = MIN
            }

            dfs(arrow, r, used)
            used[i] = false
        }
    }

    private fun isMoreLow(a: IntArray, b: IntArray): Boolean {
        for (i in MAX downTo MIN) if (a[i] != b[i]) return a[i] > b[i]
        return false
    }

    companion object {
        const val MAX = 10
        const val MIN = 0
    }
}