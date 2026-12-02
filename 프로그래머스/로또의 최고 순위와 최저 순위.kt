package 프로그래머스

class LottoPossible {
    fun solution(lottos: IntArray, win_nums: IntArray): IntArray {
        val zero = lottos.count { it == 0 }
        val match = win_nums.count { it in lottos }
        val min = minOf(MAX_GRADE - match + 1, MAX_GRADE)
        val max = maxOf(min - zero, MIN_GRADE)
        return intArrayOf(max, min)
    }

    companion object {
        const val MIN_GRADE = 1
        const val MAX_GRADE = 6
    }
}