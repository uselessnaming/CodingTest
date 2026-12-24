package 프로그래머스

class LyricsSearch {
    fun solution(words: Array<String>, queries: Array<String>): IntArray {
        val answer = IntArray(queries.size)
        val trie = Trie()
        val reverseTrie = Trie()

        for (word in words) {
            trie.add(word, 0, 1)
            reverseTrie.add(word, word.length - 1, -1)
        }

        val map = hashMapOf<String, Int>()
        for ((idx, query) in queries.withIndex()) {
            if (!map.contains(query)) {
                val type = !query.startsWith("?")
                val count = if (type) trie.count(query, 0) else reverseTrie.count(query.reversed(), 0)
                map[query] = count
            }
            answer[idx] = map[query]!!
        }

        return answer
    }

    class Trie() {
        private var cnt = 0
        private val children = hashMapOf<Char, Trie>()

        fun add(word: String, idx: Int, dir: Int) {
            if (idx < 0 || word.length == idx) {
                cnt = 1
                return
            }

            val cur = word[idx]
            if (cur !in children) children[cur] = Trie()
            children[cur]!!.add(word, idx + dir, dir)
        }

        fun count(query: String, idx: Int): Int {
            if (idx == query.length) return cnt
            if (children.isEmpty()) return 0
            if (query[idx] != '?') {
                if (query[idx] !in children) return 0
                return children[query[idx]]!!.count(query, idx + 1)
            }
            return children.values.sumOf{ it.count(query, idx + 1) }
        }
    }
}