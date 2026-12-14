package 프로그래머스

class InsertionAdvertisement {
    fun solution(play_time: String, adv_time: String, logs: Array<String>): String {
        val playTime = play_time.toTimeOnlySecond()
        val advTime = adv_time.toTimeOnlySecond()
        val viewers = LongArray(playTime + 1)

        for (log in logs) {
            val (startTime, endTime) = log.split("-").map{ it.toTimeOnlySecond() }

            viewers[startTime]++
            viewers[endTime]--
        }

        for (t in 1..playTime) { viewers[t] += viewers[t - 1] }

        var sum = viewers.slice(0 until advTime).sum()
        var max = sum
        var answer = 0
        for (i in 1..playTime - advTime) {
            sum = sum + viewers[i + advTime - 1] - viewers[i - 1]

            if (sum > max) {
                answer = i
                max = sum
            }
        }

        return answer.toTimeStamp()
    }

    private fun String.toTimeOnlySecond(): Int {
        val (hour, minute, second) = this.split(":").map{ it.toInt() }
        return (hour * HOUR_TO_MINUTE * MINUTE_TO_SECOND) + (MINUTE_TO_SECOND * minute) + second
    }

    private fun Int.toTimeStamp(): String {
        val second = this % MINUTE_TO_SECOND
        val minute = (this / MINUTE_TO_SECOND) % HOUR_TO_MINUTE
        val hour = (this / MINUTE_TO_SECOND) / HOUR_TO_MINUTE

        return "%02d:%02d:%02d".format(hour, minute, second)
    }

    companion object {
        const val HOUR_TO_MINUTE = 60
        const val MINUTE_TO_SECOND = 60
   }
}