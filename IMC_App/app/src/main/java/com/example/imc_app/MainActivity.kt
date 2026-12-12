package com.example.imc_app

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.imc_app.databinding.ActivityMainBinding
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.main)
        val nomeUsuario = intent.getStringExtra("usuario") ?: intent.getStringExtra("teste") ?: ""
        binding.tvOlaNome.text = "Olá $nomeUsuario"
        Toast.makeText(this, nomeUsuario, Toast.LENGTH_SHORT).show()
        val resumo = "Email teste kotlin android"



        binding.btEnviarEmail.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = "mailto:".toUri()
                putExtra(Intent.EXTRA_SUBJECT, "Pedido de $nomeUsuario")
                putExtra(Intent.EXTRA_TEXT, resumo)
            }

            try {
                startActivity(emailIntent)
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(this, "Nenhum aplicativo de e-mail encontrado", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btEnviarSMS.setOnClickListener {
            val telefoneDestino = "+5511954864118"
            val corpoSms = "IMC: 1000 Situação: Imenso"

            val smsIntent = Intent(Intent.ACTION_VIEW).apply {
                data = "sms:$telefoneDestino".toUri()
                putExtra(Intent.EXTRA_TEXT, corpoSms)
            }
            //val intent = Intent(Intent.ACTION_VIEW)
            //intent.setData(Uri.parse("sms:"+telefoneDestino))
            //intent.putExtra("sms_body", corpoSms)

            try {
                startActivity(smsIntent)
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(this, "Nenhum aplicativo de sms encontrado", Toast.LENGTH_SHORT).show()
            }
        }


        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}