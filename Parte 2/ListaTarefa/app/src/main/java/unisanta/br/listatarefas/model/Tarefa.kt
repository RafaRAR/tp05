package unisanta.br.listatarefas.model

data class Tarefa(
    val tarefa: String = "",
    val descricao: String = "",
    var concluida: Boolean = false,
    val id: Long
)

interface TarefaDao {
    fun adicionarTarefa(nomeTarefa: String, descricaoTarefa: String): Tarefa
    fun obterTarefas(): List<Tarefa>
}

class TarefaDaoImpl private constructor() : TarefaDao {

    private val tarefas = mutableListOf<Tarefa>()
    private var proximoId = 1L

    override fun adicionarTarefa(nomeTarefa: String, descricaoTarefa: String): Tarefa {
        val novaTarefa = Tarefa(
            tarefa = nomeTarefa,
            descricao = descricaoTarefa,
            concluida = false,
            id = proximoId++
        )
        tarefas.add(novaTarefa)
        return novaTarefa
    }

    override fun obterTarefas(): List<Tarefa> {
        return tarefas.toList()
    }

    companion object {
        @Volatile
        private var INSTANCE: TarefaDaoImpl? = null

        fun getInstance(): TarefaDaoImpl {
            return INSTANCE ?: synchronized(this) {
                val instance = INSTANCE ?: TarefaDaoImpl()
                INSTANCE = instance
                instance
            }
        }
    }
}
