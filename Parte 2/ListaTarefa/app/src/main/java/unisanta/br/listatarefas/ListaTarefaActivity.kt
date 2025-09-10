package unisanta.br.listatarefas

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import unisanta.br.listatarefas.model.TarefaDao
import unisanta.br.listatarefas.model.TarefaDaoImpl

class ListaTarefaActivity : AppCompatActivity() {
    private val tarefaDao: TarefaDao = TarefaDaoImpl.getInstance()
    private lateinit var adapter: TarefaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_tarefas)

        val recyclerViewTarefas = findViewById<RecyclerView>(R.id.recyclerView_tarefas)
        val tarefas = tarefaDao.obterTarefas()

        adapter = TarefaAdapter(tarefas) { tarefaModificada ->

        }

        recyclerViewTarefas.layoutManager = LinearLayoutManager(this)
        recyclerViewTarefas.adapter = adapter
    }
}