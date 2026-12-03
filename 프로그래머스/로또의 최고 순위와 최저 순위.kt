package 프로그래머스

class LottoPossible {
    fun solution(lottos: IntArray, win_nums: IntArray): IntArray {
        val zero = lottos.count { it == 0 }
        val match = win_nums.count { it in lottos }
        val worst = minOf(LOWEST - match + 1, HIGHEST)
        val best = maxOf(worst - zero, LOWEST)
        return intArrayOf(best, worst)
    }

    companion object {
        const val HIGHEST = 1
        const val LOWEST = 6
    }
}