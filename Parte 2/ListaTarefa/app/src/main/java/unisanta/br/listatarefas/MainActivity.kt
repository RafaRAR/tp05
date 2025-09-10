package unisanta.br.listatarefas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import unisanta.br.listatarefas.model.TarefaDao
import unisanta.br.listatarefas.model.TarefaDaoImpl

class MainActivity : AppCompatActivity() {
    private val tarefaDao: TarefaDao = TarefaDaoImpl.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextnomeTarefa = findViewById<EditText>(R.id.editText_tarefa)
        val editTextDescricao = findViewById<EditText>(R.id.editText_descricao)
        val buttonAdicionar = findViewById<Button>(R.id.button_adicionar)
        val buttonListarTarefas = findViewById<Button>(R.id.button_listar_tarefas)

        buttonAdicionar.setOnClickListener {
            val nome = editTextnomeTarefa.text.toString().trim()
            val descricao = editTextDescricao.text.toString().trim()

            if (nome.isNotBlank()) {
                tarefaDao.adicionarTarefa(nome, descricao)
                editTextnomeTarefa.text.clear()
                editTextDescricao.text.clear()
                Toast.makeText(this, "Tarefa adicionada!", Toast.LENGTH_SHORT).show()
            } else {
                editTextnomeTarefa.error = "O nome da tarefa é obrigatório"
            }
        }

        buttonListarTarefas.setOnClickListener {
            val intentParaListar = Intent(this, ListaTarefaActivity::class.java)
            startActivity(intentParaListar)
        }
    }
}
