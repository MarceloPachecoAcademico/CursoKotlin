package com.example.casdastro_app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.casdastro_app.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btAcessar.setOnClickListener {
            val usuario = binding.etUsuario.text.toString().trim()
            val senha = binding.etSenha.text.toString()

            val telaMain = Intent(this, MainActivity::class.java).apply {
                putExtra("usuario", usuario)
            }
            startActivity(telaMain)


            /*if ((usuario == "Marcelo") && (senha == "123")) {
                val telaMain = Intent(this, MainActivity::class.java).apply {
                    putExtra("usuario", usuario)
                }
                startActivity(telaMain)
            } else {
                Toast.makeText(this, "Usuário e/ou senha inválido(s).", Toast.LENGTH_SHORT).show()
            }*/
        }

        binding.btSairLogin.setOnClickListener {
            finishAndRemoveTask()
        }

        binding.btBiometria.setOnClickListener {
            Toast.makeText(this, binding.etUsuario.text.toString(), Toast.LENGTH_SHORT).show()
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
}