package unisanta.br.listafilmes

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import unisanta.br.listafilmes.model.Filme // Certifique-se que a importação está correta

class FilmeAdapter(private val filmes: List<Filme>) :
    RecyclerView.Adapter<FilmeAdapter.ViewHolder>() {

    // ViewHolder agora precisa de referências para os TextViews de gênero e avaliação
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewTitulo: TextView = itemView.findViewById(R.id.textView_tituloFilme)
        val textViewGenero: TextView = itemView.findViewById(R.id.textViewGenre) // ID do item_filme.xml
        val textViewAvaliacao: TextView = itemView.findViewById(R.id.textViewRating) // ID do item_filme.xml
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_filme, parent, false) // Usa o item_filme.xml
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val filme = filmes[position]

        holder.textViewTitulo.text = filme.titulo

        // Configurar o texto para Gêneros
        if (filme.generos.isNotEmpty()) {
            holder.textViewGenero.text = "Gênero: ${filme.generos.joinToString(", ")}"
            holder.textViewGenero.visibility = View.VISIBLE // Mostra o TextView se houver gêneros
        } else {
            holder.textViewGenero.text = "Gênero: Não especificado" // Ou oculte com View.GONE
            // holder.textViewGenero.visibility = View.GONE
        }

        // Configurar o texto para Avaliação
        holder.textViewAvaliacao.text = "Avaliação: ${filme.avaliacao}/10"
    }

    override fun getItemCount(): Int {
        return filmes.size
    }
}