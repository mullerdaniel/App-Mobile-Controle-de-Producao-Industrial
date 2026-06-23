package com.example.app_industrial

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RelatorioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_relatorio)

        val tvMaquina = findViewById<TextView>(R.id.tvMaquinaResult)
        val tvTurno = findViewById<TextView>(R.id.tvTurnoResult)
        val tvProduzidas = findViewById<TextView>(R.id.tvProduzidasResult)
        val tvRejeitadas = findViewById<TextView>(R.id.tvRejeitadasResult)
        val tvAprovadas = findViewById<TextView>(R.id.tvAprovadasResult)
        val tvPercentual = findViewById<TextView>(R.id.tvPercentualResult)
        val tvSituacao = findViewById<TextView>(R.id.tvSituacaoResult)
        val btnNovoRegistro = findViewById<Button>(R.id.btnNovoRegistro)

        val maquina = intent.getStringExtra("MAQUINA") ?: "—"
        val turno = intent.getStringExtra("TURNO") ?: "—"
        val produzidas = intent.getIntExtra("PRODUZIDAS", 0)
        val rejeitadas = intent.getIntExtra("REJEITADAS", 0)
        val aprovadas = intent.getIntExtra("APROVADAS", 0)
        val percentual = intent.getStringExtra("PERCENTUAL") ?: "—"
        val situacao = intent.getStringExtra("SITUACAO") ?: "—"

        tvMaquina.text = maquina
        tvTurno.text = turno
        tvProduzidas.text = "$produzidas peças"
        tvRejeitadas.text = "$rejeitadas peças"
        tvAprovadas.text = "$aprovadas peças"
        tvPercentual.text = percentual
        tvSituacao.text = situacao

        val cor = when {
            situacao.contains("EXCELENTE") -> 0xFF4CAF50.toInt()
            situacao.contains("ATENÇÃO")   -> 0xFFFF9800.toInt()
            else                           -> 0xFFF44336.toInt()
        }
        tvSituacao.setTextColor(cor)

        btnNovoRegistro.setOnClickListener {
            finish()
        }
    }
}