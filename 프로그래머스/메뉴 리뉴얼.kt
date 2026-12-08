package 프로그래머스

class RenewalMenu {
    private val combs = mutableListOf<String>()

    fun solution(orders: Array<String>, course: IntArray): Array<String> {
        val answer = mutableListOf<String>()

        for (c in course) {
            combs.clear()

            getAllCombinations(c, orders)
            val counts = combs.groupingBy{it}
                .eachCount()

            val maxCount = counts.maxByOrNull { it.value }?.value ?: continue

            if (maxCount == 1) continue

            val res = counts.filter{ it.value == maxCount }.keys
            answer.addAll(res)
        }

        return answer.sorted().toTypedArray()
    }

    private fun getAllCombinations(n: Int, orders: Array<String>) {
        val comb = mutableListOf<String>()

        fun splitOrder(targetLen: Int, curIdx: Int, cur: String, order: String) {
            if (cur.length == targetLen) {
                comb.add(cur)
                return
            }

            for (i in curIdx + 1 until order.length) {
                splitOrder(targetLen, i, cur + order[i], order)
            }
        }

        for (order in orders) {
            val sortedOrder = order.toList().sorted().joinToString("")
            if (order.length < n) {
                continue
            } else if (order.length == n) {
                combs.add(sortedOrder)
                continue
            }

            splitOrder(n, -1, "", sortedOrder)
            combs.addAll(comb)
            comb.clear()
        }
    }
}