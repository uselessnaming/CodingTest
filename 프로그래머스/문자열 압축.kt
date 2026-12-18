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
            var bef = chunked.first()
            var cnt = 1

            for (idx in 1 until chunked.size) {
                if (chunked[idx] == bef) {
                    cnt++
                } else {
                    sb.append(if (cnt == 1) bef else "$cnt$bef")
                    cnt = 1
                    bef = chunked[idx]
                }
            }

            if (cnt != 0) {
                sb.append(if (cnt == 1) bef else "$cnt$bef")
            }

            val result = sb.toString()
            if (result.length < answer.length) answer = result
        }
    }
}