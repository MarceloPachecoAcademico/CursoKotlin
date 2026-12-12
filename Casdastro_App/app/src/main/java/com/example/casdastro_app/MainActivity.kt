package com.example.casdastro_app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.casdastro_app.databinding.ActivityMainBinding
import android.content.Intent
import android.widget.Toast
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var bd : DataBaseHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        bd = DataBaseHandler(this)
        setContentView(binding.main)

        val nomeUsuario = intent.getStringExtra("usuario") ?: intent.getStringExtra("teste") ?: ""
        binding.tvOlaNome.text = "Olá $nomeUsuario"

        binding.btSalvar.setOnClickListener {
            if (binding.etNome.text.toString() != ""){
                val age = Agenda(
                    0,
                    binding.etNome.text.toString(),
                    binding.etCelular.text.toString(),
                    binding.etEmail.text.toString(),
                    binding.etDataCadastro.text.toString()
                )
                bd.incluirAgenda(age)
                limpar()
            }
            else{
                Toast.makeText(this, "Preencha o campo Nome", Toast.LENGTH_LONG).show()
            }
            Toast.makeText(this, "Salvou cachorro", Toast.LENGTH_SHORT).show()
        }

        binding.btEditar.setOnClickListener {
            if (binding.etNome.text.toString() != ""){
                val age = Agenda(
                    binding.etID.text.toString().toInt(),
                    binding.etNome.text.toString(),
                    binding.etCelular.text.toString(),
                    binding.etEmail.text.toString(),
                    binding.etDataCadastro.text.toString()
                )
                bd.alterarAgenda(age)
                limpar()
            }
            else{
                Toast.makeText(this, "Selecione", Toast.LENGTH_LONG).show()
            }
            Toast.makeText(this, "Editou cachorro", Toast.LENGTH_SHORT).show()
        }

        binding.btExcluir.setOnClickListener {
            if(binding.etID.text.toString() != ""){
                AlertDialog.Builder(this)
                    .setTitle("Confirmação de Exclusão")
                    .setMessage("Deseja realmente excluir este resgisro?")
                    .setCancelable(false)
                    .setPositiveButton("Sim"){dialog, which ->
                        excluir(binding.etID.text.toString().toInt())
                        limpar()
                        Toast.makeText(this, "Item excluído", Toast.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("Não"){dialog, which ->
                        dialog.dismiss()
                    }
                    .show()
            }
            else{
                Toast.makeText(this, "Selecione um cliente", Toast.LENGTH_LONG).show()
            }
            Toast.makeText(this, "Excluiu cachorro", Toast.LENGTH_SHORT).show()
        }

        binding.btConsultar.setOnClickListener {
            if(binding.etID.text.toString()!=""){
                val age: Agenda?
                age = bd.pesquisar(binding.etID.text.toString().toInt())
                if(age != null){
                    binding.etNome.setText(age.nome)
                    binding.etCelular.setText(age.telefone)
                    binding.etEmail.setText(age.email)
                    binding.etDataCadastro.setText(age.dataCadastro)
                }
                else{
                    Toast.makeText(this, "@StringRegistro não encontrado", Toast.LENGTH_LONG).show()
                }
            }
            else{
                Toast.makeText(this, "Informe um ID", Toast.LENGTH_LONG).show()
            }
        }

        binding.btLimpar.setOnClickListener {
            limpar()
            Toast.makeText(this, "Limpou cachorro", Toast.LENGTH_SHORT).show()
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun limpar(){
        binding.etID.setText("")
        binding.etNome.setText("")
        binding.etCelular.setText("")
        binding.etEmail.setText("")
        binding.etDataCadastro.setText("")
    }

    fun excluir(id : Int){
        bd.excluirAgenda(id)
    }

}