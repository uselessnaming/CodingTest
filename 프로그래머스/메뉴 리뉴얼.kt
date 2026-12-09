package 프로그래머스

class RenewalMenu {
    fun solution(orders: Array<String>, course: IntArray): Array<String> {
        val answer = mutableListOf<String>()

        for (c in course) {
            val combs = getAllCombinations(c, orders)
            val counts = combs.groupingBy{it}
                .eachCount()

            val maxCount = counts.maxByOrNull { it.value }?.value ?: continue

            if (maxCount == 1) continue

            val res = counts.filter{ it.value == maxCount }.keys
            answer.addAll(res)
        }

        return answer.sorted().toTypedArray()
    }

    private fun getAllCombinations(n: Int, orders: Array<String>): List<String> {
        val combs = mutableListOf<String>()

        fun splitOrder(targetLen: Int, curIdx: Int, used: Int, order: String) {
            if (used.countOneBits() == targetLen) {
                val sb = StringBuilder()
                var rest = used
                while (rest != 0) {
                    val u = rest.countTrailingZeroBits()
                    sb.append(order[u])
                    rest = rest and (rest - 1)
                }
                combs.add(sb.toString())
                return
            }

            for (i in curIdx + 1 until order.length) {
                splitOrder(targetLen, i, used or (1 shl i), order)
            }
        }

        for (idx in orders.indices) {
            val sortedOrder = orders[idx].toList().sorted().joinToString("")
            if (orders[idx].length < n) continue

            splitOrder(n, -1, 0, sortedOrder)
        }

        return combs
    }
}