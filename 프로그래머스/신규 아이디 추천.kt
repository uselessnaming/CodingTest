package 프로그래머스

class RecommendationNewId {
    fun solution(new_id: String): String {
        val regex3 = Regex("[$POINT]+")
        val step1 = new_id.lowercase()
        val step2 = step1.filter{ it.isLetter() || it.isDigit() || it in availableSymbol }
        val step3 = step2.replace(regex3, POINT.toString())
        val step4 = step3.removeFirstOrLastPoint()
        val step5 = step4.ifEmpty { EMPTY_ALPHA }
        val step6 = if (step5.length >= MAX_LETTER_NUMBER) step5.take(MAX_LETTER_NUMBER - 1) else step5
        val step6next = step6.removeFirstOrLastPoint()
        var step7 = step6next

        if (step7.length <= MIN_LETTER_NUMBER) {
            val letter = step7.last()
            while(step7.length < MIN_LETTER_NUMBER + 1) {
                step7 += letter.toString()
            }
        }

        return step7
    }

    private fun String.removeFirstOrLastPoint(): String {
        if (this.isEmpty()) return ""
        if (this.length == 1) {
            if (this == POINT.toString()) return ""
            else return this
        }
        val result = if (this.first() == POINT && this.last() == POINT) {
            this.substring(1, this.lastIndex)
        } else if (this.first() == POINT) {
            this.drop(1)
        } else if (this.last() == POINT) {
            this.dropLast(1)
        } else {
            this
        }
        return result
    }

    companion object {
        val availableSymbol = listOf('.', '-', '_')
        const val MAX_LETTER_NUMBER = 16
        const val MIN_LETTER_NUMBER = 2
        const val POINT = '.'
        const val EMPTY_ALPHA = "a"
    }
}