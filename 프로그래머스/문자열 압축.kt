package 프로그래머스

class StringCompression {
    class Solution {
        var answer = ""
        fun solution(s: String): Int {
            answer = s
            for (i in 1..s.length / 2) {
                zipS(s, i)
            }

            return answer.length
        }

        private fun zipS(s: String, len: Int) {
            val chunked = s.chunked(len)
            val sb = StringBuilder()
            var prev = chunked.first()
            var cnt = 1

            for (idx in 1 until chunked.size) {
                if (chunked[idx] == prev) {
                    cnt++
                } else {
                    sb.append(if (cnt == 1) prev else "$cnt$prev")
                    cnt = 1
                    prev = chunked[idx]
                }
            }

            sb.append(if (cnt == 1) prev else "$cnt$prev")

            val result = sb.toString()
            if (result.length < answer.length) answer = result
        }
    }
}