package unisanta.br.listatarefas

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import unisanta.br.listatarefas.model.Tarefa

class TarefaAdapter(
    private val tarefas: List<Tarefa>,
    private val onTarefaConcluidaStateChanged: (tarefa: Tarefa) -> Unit
) : RecyclerView.Adapter<TarefaAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewTarefa: TextView = itemView.findViewById(R.id.textView_tituloTarefa)
        val textViewDescricao: TextView = itemView.findViewById(R.id.textView_descricaoTarefa)
        val concluidaCheckBox: CheckBox = itemView.findViewById(R.id.checkbox_concluida)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarefa, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val tarefa = tarefas[position]

        holder.textViewTarefa.text = tarefa.tarefa
        holder.textViewDescricao.text = tarefa.descricao
        holder.concluidaCheckBox.isChecked = tarefa.concluida
        aplicarEstilosVisuais(holder, tarefa)

        holder.concluidaCheckBox.setOnCheckedChangeListener(null)

        holder.concluidaCheckBox.setOnCheckedChangeListener { _, isChecked ->
            tarefa.concluida = isChecked
            aplicarEstilosVisuais(holder, tarefa)
            onTarefaConcluidaStateChanged(tarefa)
        }

        holder.itemView.setOnClickListener {
            holder.concluidaCheckBox.isChecked = !holder.concluidaCheckBox.isChecked
        }
    }

    private fun aplicarEstilosVisuais(holder: ViewHolder, tarefa: Tarefa) {
        if (tarefa.concluida) {
            holder.textViewTarefa.paintFlags = holder.textViewTarefa.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.textViewDescricao.paintFlags = holder.textViewDescricao.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, R.color.cinza_claro_concluido))
        } else {
            holder.textViewTarefa.paintFlags = holder.textViewTarefa.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.textViewDescricao.paintFlags = holder.textViewDescricao.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, android.R.color.transparent))
        }
    }

    override fun getItemCount(): Int {
        return tarefas.size
    }
}
