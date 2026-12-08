package 프로그래머스

class MultiLevelSales {
    private val employees = hashMapOf<String, Int>()
    private val parents = hashMapOf<String, String>()

    fun solution(enroll: Array<String>, referral: Array<String>, seller: Array<String>, amount: IntArray): IntArray {
        setEmployees(enroll)
        setParent(enroll, referral)
        calculateFee(seller, amount)

        return enroll.map { employee -> employees[employee]!! }.toIntArray()
    }

    private fun setEmployees(enroll: Array<String>) {
        for (e in enroll) employees[e] = 0
    }

    private fun setParent(enroll: Array<String>, referral: Array<String>) {
        for (idx in referral.indices) {
            parents[enroll[idx]] = referral[idx]
        }
    }

    private fun calculateFee(seller: Array<String>, amount: IntArray) {
        for (idx in seller.indices) {
            distributeProfitToParent(seller[idx], amount[idx] * UNIT_PRICE)
        }
    }

    private fun distributeProfitToParent(employee: String, profit: Int) {
        if (profit <= 0) return

        val parentProfit = profit / 10
        val myProfit = profit - parentProfit

        employees[employee] = employees[employee]!! + myProfit
        if (parents[employee] == UNREFERRAL) return

        distributeProfitToParent(parents[employee]!!, parentProfit)
    }

    companion object {
        const val UNIT_PRICE = 100
        const val UNREFERRAL = "-"
    }
}