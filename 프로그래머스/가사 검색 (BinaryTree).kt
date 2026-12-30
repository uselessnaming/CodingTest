package 프로그래머스

class LyricsSearchWithBinarySearch {
    fun solution(words: Array<String>, queries: Array<String>): IntArray {
        val front = HashMap<Int, List<String>>()
        val back = HashMap<Int, List<String>>()
        for ((len, list) in words.groupBy { it.length }) {
            front[len] = list.sorted()
            back[len] = list.map { it.reversed() }.sorted()
        }

        return IntArray(queries.size) { idx ->
            val query = queries[idx]
            val leading = query.startsWith("?")
            val list = (if (leading) back else front)[query.length] ?: return@IntArray 0
            val q = if (leading) query.reversed() else query
            val from = lowerBound(list, q.replace('?', '{'))
            val to = lowerBound(list, q.replace('?', 'a'))
            from - to
        }
    }

    private fun lowerBound(list: List<String>?, key: String): Int {
        if (list == null) return 0

        var low = 0
        var high = list.size
        while (low < high) {
            val mid = (low + high) / 2
            if (list[mid] < key) low = mid + 1 else high = mid
        }
        return low
    }
}