package 프로그래머스

class PillarAndBeamInstallation {
    private val structure = mutableSetOf<List<Int>>()

    fun solution(n: Int, build_frame: Array<IntArray>): Array<IntArray> {

        for ((x, y, a, b) in build_frame) {
            val item = listOf(x, y, a)
            if (b == INSTALL) {
                structure.add(item)
                if (!isAllValid()) structure.remove(item)
            } else {
                structure.remove(item)
                if (!isAllValid()) structure.add(item)
            }
        }

        return structure.sortedWith(compareBy({ it[0] }, { it[1] }, { it[2] }))
            .map{ it.toIntArray() }
            .toTypedArray()
    }

    private fun isAllValid(): Boolean = structure.all { (x, y, a) ->
        if (a == PILLAR) isPillarOk(x, y) else isBeamOk(x, y)
    }

    private fun isPillarOk(x: Int, y: Int): Boolean {
        return y == 0 || listOf(x, y - 1, PILLAR) in structure
                || listOf(x - 1, y, BEAM) in structure
                || listOf(x, y, BEAM) in structure
    }

    private fun isBeamOk(x: Int, y: Int): Boolean {
        return listOf(x, y - 1, PILLAR) in structure
                || listOf(x + 1, y - 1, PILLAR) in structure
                || (listOf(x - 1, y, BEAM) in structure && listOf(x + 1, y, BEAM) in structure)
    }

    companion object {
        const val PILLAR = 0
        const val BEAM = 1
        const val INSTALL = 1
        const val REMOVE = 0
    }
}