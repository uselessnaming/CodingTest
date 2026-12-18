package 프로그래머스

class StringCompression {
    var answer = Int.MAX_VALUE
    fun solution(s: String): Int {
        answer = s.length
        for (i in 1..s.length / 2) {
            zipS(s, i)
        }

        return answer
    }

    private fun zipS(s: String, len: Int) {
        val chunked = s.chunked(len)
        var res = 0
        var prev = chunked.first()
        var cnt = 1

        for (idx in 1 until chunked.size) {
            if (chunked[idx] == prev) {
                cnt++
            } else {
                res += if (cnt == 1) prev.length else cnt.toString().length + prev.length
                cnt = 1
                prev = chunked[idx]
            }
        }

        res += if (cnt == 1) prev.length else cnt.toString().length + prev.length

        if (res < answer) answer = res
    }
}