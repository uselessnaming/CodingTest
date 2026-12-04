package 프로그래머스

class LottoPossible {
    fun solution(lottos: IntArray, win_nums: IntArray): IntArray {
        val zero = lottos.count { it == 0 }
        val match = win_nums.count { it in lottos }
        val worst = maxOf(WORST_RANK - match + 1, WORST_RANK)
        val best = minOf(worst - zero, BEST_RANK)
        return intArrayOf(best, worst)
    }

    companion object {
        const val BEST_RANK = 1
        const val WORST_RANK = 6
    }
}