package 프로그래머스

class InsertionAdvertisement {
    fun solution(play_time: String, adv_time: String, logs: Array<String>): String {
        val playTime = play_time.toTimeOnlySecond()
        val advTime = adv_time.toTimeOnlySecond()
        val alltime = IntArray(playTime + 1)

        for (log in logs) {
            val (startTime, endTime) = log.split("-").map{ it.toTimeOnlySecond() }

            alltime[startTime]++
            alltime[endTime]--
        }

        for (t in 1..playTime) { alltime[t] += alltime[t - 1] }

        var sum = alltime.slice(0 until advTime).fold(0L) { a, b -> a + b }
        var max = sum
        var answer = 0
        for (i in 1..playTime - advTime) {
            sum = sum + alltime[i + advTime - 1] - alltime[i]

            if (sum > max) {
                answer = i
                max = sum
            }
        }

        return answer.toTimeStamp()
    }

    private fun String.toTimeOnlySecond(): Int {
        val (hour, minute, second) = this.split(":").map{ it.toInt() }
        return (hour * HOUR_TO_MINUTE * MINUTE_TO_SECOND) + (HOUR_TO_MINUTE * minute) + second
    }

    private fun Int.toTimeStamp(): String {
        val second = this % MINUTE_TO_SECOND
        val minute = (this / MINUTE_TO_SECOND) % HOUR_TO_MINUTE
        val hour = (this / MINUTE_TO_SECOND) / HOUR_TO_MINUTE

        return "%02d:%02d:%02d".format(hour, minute, second)
    }

    private fun Int.formatTime(): String = this.toString().padStart(2, '0')

    companion object {
        const val HOUR_TO_MINUTE = 60
        const val MINUTE_TO_SECOND = 60
        const val MAX_HOUR = 99
        const val MAX_MINUTE = 59

        const val DEFAULT = "00:00:00"
    }
}