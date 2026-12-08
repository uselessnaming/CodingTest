package 프로그래머스

class RecommendationNewId {
    fun solution(new_id: String): String {
        val regex2 = Regex("[^a-z0-9._-]")
        val regex3 = Regex("[$POINT]+")
        val step1 = new_id.lowercase()
        val step2 = step1.replace(regex2, BLANK)
        val step3 = step2.replace(regex3, POINT.toString())
        val step4 = step3.trim(POINT)
        val step5 = step4.ifEmpty { EMPTY_ALPHA }
        val step6 = if (step5.length >= MAX_LETTER_NUMBER) step5.take(MAX_LETTER_NUMBER - 1) else step5
        val step6next = step6.trim(POINT)
        var step7 = step6next

        if (step7.length <= MIN_LETTER_NUMBER) {
            val letter = step7.last()
            while(step7.length < MIN_LETTER_NUMBER + 1) {
                step7 += letter.toString()
            }
        }

        return step7
    }

    companion object {
        val availableSymbol = listOf('.', '-', '_')
        const val MAX_LETTER_NUMBER = 16
        const val MIN_LETTER_NUMBER = 2
        const val POINT = '.'
        const val BLANK = ""
        const val EMPTY_ALPHA = "a"
    }
}