package unisanta.br.listafilmes

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import unisanta.br.listafilmes.model.FilmeDaoImpl

class ListaFilmesActivity : AppCompatActivity() {
    private val filmeDao = FilmeDaoImpl() // A mesma instância do DAO será usada devido ao companion object

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_filmes) // Certifique-se que este é o nome correto do seu layout XML

        val recyclerViewFilmes = findViewById<RecyclerView>(R.id.recyclerView_filmes)
        val filmes = filmeDao.obterFilmes()

        recyclerViewFilmes.layoutManager = LinearLayoutManager(this)
        recyclerViewFilmes.adapter = FilmeAdapter(filmes) // Passa a lista de filmes para o adapter
    }
}