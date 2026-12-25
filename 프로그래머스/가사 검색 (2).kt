package 프로그래머스

class LyricsSearch {
    fun solution(words: Array<String>, queries: Array<String>): IntArray {
        val answer = IntArray(queries.size)
        val trie = Trie()
        val reverseTrie = Trie()

        for (word in words) {
            trie.add(word, false)
            reverseTrie.add(word, true)
        }

        val map = hashMapOf<String, Int>()
        for ((idx, query) in queries.withIndex()) {
            if (!map.contains(query)) {
                val isSuffixWildcard = !query.startsWith("?")
                val count = if (isSuffixWildcard) trie.count(query) else reverseTrie.count(query.reversed())
                map[query] = count
            }
            answer[idx] = map[query]!!
        }

        return answer
    }

    class Trie() {
        private val lengthCount = hashMapOf<Int, Int>()
        private val children = hashMapOf<Char, Trie>()

        fun add(word: String, reversed: Boolean) {
            var node = this
            node.lengthCount.merge(word.length, 1, Int::plus)
            for (k in word.indices) {
                val ch = if (reversed) word[word.length - 1 - k] else word[k]
                node = node.children.getOrPut(ch) { Trie() }
                node.lengthCount.merge(word.length, 1, Int::plus)
            }
        }

        fun count(query: String): Int {
            var node = this
            for (ch in query) {
                if (ch == '?') break
                node = node.children[ch] ?: return 0
            }
            return node.lengthCount[query.length] ?: 0
        }
    }
}