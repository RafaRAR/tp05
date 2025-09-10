package unisanta.br.listafilmes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import unisanta.br.listafilmes.model.Filme // Importe a classe Filme
import unisanta.br.listafilmes.model.FilmeDaoImpl // Importe FilmeDaoImpl

class MainActivity : AppCompatActivity() {

    private val filmeDao = FilmeDaoImpl() // Instância do DAO

    // Declaração das Views
    private lateinit var editTextTitulo: EditText
    private lateinit var checkBoxAction: CheckBox
    private lateinit var checkBoxComedy: CheckBox
    private lateinit var checkBoxDrama: CheckBox
    // Adicione mais referências de CheckBox se você tiver mais gêneros no XML
    private lateinit var seekBarRating: SeekBar
    private lateinit var textViewRatingValue: TextView
    private lateinit var buttonAdicionar: Button
    private lateinit var buttonListarFilmes: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicialização das Views
        editTextTitulo = findViewById(R.id.editText_titulo)
        checkBoxAction = findViewById(R.id.checkBoxAction)
        checkBoxComedy = findViewById(R.id.checkBoxComedy)
        checkBoxDrama = findViewById(R.id.checkBoxDrama)
        // Inicialize outros CheckBoxes aqui, se houver (ex: findViewById(R.id.checkBoxFiccao))
        seekBarRating = findViewById(R.id.seekBarRating)
        textViewRatingValue = findViewById(R.id.textViewRatingValue)
        buttonAdicionar = findViewById(R.id.button_adicionar)
        buttonListarFilmes = findViewById(R.id.button_listar_filmes)

        // Configurar o listener para o SeekBar atualizar o TextView
        seekBarRating.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textViewRatingValue.text = "$progress/10" // Atualiza o texto da avaliação
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                // Pode ser usado para alguma ação quando o usuário começa a arrastar
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                // Pode ser usado para alguma ação quando o usuário para de arrastar
            }
        })

        buttonAdicionar.setOnClickListener {
            val titulo = editTextTitulo.text.toString().trim() // .trim() para remover espaços em branco
            val generosSelecionados = mutableListOf<String>()

            if (checkBoxAction.isChecked) {
                generosSelecionados.add("Ação")
            }
            if (checkBoxComedy.isChecked) {
                generosSelecionados.add("Comédia")
            }
            if (checkBoxDrama.isChecked) {
                generosSelecionados.add("Drama")
            }
            // Adicione verificações para outros CheckBoxes aqui (ex: if (checkBoxFiccao.isChecked) { ... })

            val avaliacao = seekBarRating.progress

            if (titulo.isBlank()) {
                Toast.makeText(this, "Por favor, insira o título do filme.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener // Sai do listener se o título estiver em branco
            }

            // Opcional: Validar se pelo menos um gênero foi selecionado
            // if (generosSelecionados.isEmpty()) {
            //     Toast.makeText(this, "Por favor, selecione pelo menos um gênero.", Toast.LENGTH_SHORT).show()
            //     return@setOnClickListener
            // }

            val filme = Filme(titulo, generosSelecionados, avaliacao)
            filmeDao.adicionarFilme(filme)

            // Limpar campos após adicionar
            editTextTitulo.text.clear()
            checkBoxAction.isChecked = false
            checkBoxComedy.isChecked = false
            checkBoxDrama.isChecked =false
            // Desmarque outros CheckBoxes aqui (ex: checkBoxFiccao.isChecked = false)
            seekBarRating.progress = 0 // Reseta o SeekBar para o valor inicial
            // textViewRatingValue.text = "0/10" // Já é atualizado pelo listener do SeekBar ao resetar

            Toast.makeText(this, "Filme '${filme.titulo}' adicionado!", Toast.LENGTH_SHORT).show()
        }

        buttonListarFilmes.setOnClickListener {
            val intent = Intent(this, ListaFilmesActivity::class.java)
            startActivity(intent)
        }
    }
}