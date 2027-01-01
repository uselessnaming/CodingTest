package 프로그래머스

class CandidateKey {
    lateinit var relation: Array<Array<String>>
    private val minList = ArrayList<Int>()

    fun solution(relation: Array<Array<String>>): Int {
        this.relation = relation
        val n = relation[0].size
        var answer = 0

        for (i in 1 until (1 shl n)) {
            if (!checkUnique(n, i)) continue
            if (!checkMinimum(i)) continue

            minList.add(i)
            answer++
        }

        return answer
    }

    private fun checkUnique(n: Int, idx: Int): Boolean {
        val list = ArrayList<Int>()

        for (i in 0 until n) {
            val bit = 1 shl i
            if (idx and bit != 0) list.add(i)
        }

        val uniqueSet = HashSet<String>()

        for (tuple in relation) {
            val sb = StringBuilder()
            for (idx in list) {
                sb.append(tuple[idx]).append(SEPARATOR)
            }
            uniqueSet.add(sb.toString())
        }

        return uniqueSet.size >= relation.size
    }

    private fun checkMinimum(idx: Int): Boolean = minList.all { key -> key and idx != key }

    companion object {
        const val SEPARATOR = "/"
    }
}