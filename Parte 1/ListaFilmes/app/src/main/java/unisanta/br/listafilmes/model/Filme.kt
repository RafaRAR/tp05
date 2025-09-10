package unisanta.br.listafilmes.model

data class Filme(
    val titulo: String = "",
    val generos: List<String> = emptyList(), // Correto
    val avaliacao: Int = 0                   // Correto
)

interface FilmeDao {
    fun adicionarFilme(filme: Filme)
    fun obterFilmes(): List<Filme>
}

class FilmeDaoImpl : FilmeDao {
    companion object {
        // Esta lista será compartilhada entre as activities.
        // Para uma solução mais robusta em apps maiores, considere ViewModels com SavedStateHandle,
        // um banco de dados local (Room), ou passar os dados via Intent (se a lista não for muito grande).
        // Mas para este exemplo, o companion object funcionará.
        private val filmes = mutableListOf<Filme>()
    }

    override fun adicionarFilme(filme: Filme) {
        filmes.add(filme) // Não precisa de Companion.filmes.add, apenas filmes.add
    }

    override fun obterFilmes(): List<Filme> {
        return filmes // Não precisa de Companion.filmes, apenas filmes
    }
}