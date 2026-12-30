package 프로그래머스

class OpenChatting {
    fun solution(record: Array<String>): Array<String> {
        val result = mutableListOf<Pair<String, String>>()
        val info = mutableMapOf<String, String>()

        for (r in record) {
            val split = r.split(' ')
            val cmd = split[0]
            val id = split[1]

            when(cmd) {
                Command.Enter.name -> {
                    info[id] = split[2]

                    result.add(id to cmd)
                }

                Command.Leave.name -> {
                    result.add(id to cmd)
                }

                Command.Change.name -> {
                    info[id] = split[2]
                }
            }
        }

        return result.map { (id, cmd) ->
            when(cmd) {
                Command.Enter.name -> "${info[id]}님이 들어왔습니다."

                Command.Leave.name -> "${info[id]}님이 나갔습니다."

                else -> ""
            }
        }.toTypedArray()
    }

    private enum class Command {
        Enter, Leave, Change
    }
}
