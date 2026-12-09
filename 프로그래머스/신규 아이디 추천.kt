package 프로그래머스

class RecommendationNewId {
    fun solution(new_id: String): String {
        val step1 = new_id.lowercase()
        val step2 = step1.replace(invalidChars, BLANK)
        val step3 = step2.replace(consecutiveDots, POINT.toString())
        val step4 = step3.trim(POINT)
        val step5 = step4.ifEmpty { EMPTY_ALPHA }
        val step6 = step5.take(MAX_LETTER_NUMBER)
        val step6trimmed = step6.trim(POINT)
        val step7 = step6trimmed.padEnd(MIN_LETTER_NUMBER, step6trimmed.last())

        return step7
    }

    companion object {
        const val MAX_LETTER_NUMBER = 15
        const val MIN_LETTER_NUMBER = 3
        const val POINT = '.'
        const val BLANK = ""
        const val EMPTY_ALPHA = "a"
        val invalidChars = Regex("[^a-z0-9._-]")
        val consecutiveDots = Regex("[$POINT]+")
    }
}