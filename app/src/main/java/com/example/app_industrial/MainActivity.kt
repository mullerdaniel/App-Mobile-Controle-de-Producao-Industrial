package com.example.app_industrial

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etMaquina = findViewById<EditText>(R.id.etMaquina)
        val etProduzidas = findViewById<EditText>(R.id.etProduzidas)
        val etRejeitadas = findViewById<EditText>(R.id.etRejeitadas)
        val spinnerTurno = findViewById<Spinner>(R.id.spinnerTurno)
        val btnGerarRelatorio = findViewById<Button>(R.id.btnGerarRelatorio)

        val turnos = resources.getStringArray(R.array.turnos)
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, turnos)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTurno.adapter = adapter

        btnGerarRelatorio.setOnClickListener {

            val maquina = etMaquina.text.toString().trim()
            val produzidasStr = etProduzidas.text.toString().trim()
            val rejeitadasStr = etRejeitadas.text.toString().trim()
            val turnoSelecionado = spinnerTurno.selectedItemPosition

            if (maquina.isEmpty()) {
                etMaquina.error = "Informe o nome da máquina"
                return@setOnClickListener
            }
            if (produzidasStr.isEmpty()) {
                etProduzidas.error = "Informe a quantidade produzida"
                return@setOnClickListener
            }
            if (rejeitadasStr.isEmpty()) {
                etRejeitadas.error = "Informe a quantidade rejeitada"
                return@setOnClickListener
            }
            if (turnoSelecionado == 0) {
                Toast.makeText(this, "Selecione um turno", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val produzidas = produzidasStr.toInt()
            val rejeitadas = rejeitadasStr.toInt()

            if (rejeitadas > produzidas) {
                etRejeitadas.error = "Rejeitadas não pode ser maior que produzidas"
                return@setOnClickListener
            }

            val aprovadas = produzidas - rejeitadas
            val percentual = (rejeitadas.toDouble() * 100) / produzidas
            val percentualFormatado = String.format("%.2f%%", percentual)

            val situacao = when {
                percentual <= 3.0 -> "✅ EXCELENTE"
                percentual <= 7.0 -> "⚠️ ATENÇÃO"
                else -> "🚨 CRÍTICA"
            }

            val turno = turnos[turnoSelecionado]

            val intent = Intent(this, RelatorioActivity::class.java)
            intent.putExtra("MAQUINA", maquina)
            intent.putExtra("TURNO", turno)
            intent.putExtra("PRODUZIDAS", produzidas)
            intent.putExtra("REJEITADAS", rejeitadas)
            intent.putExtra("APROVADAS", aprovadas)
            intent.putExtra("PERCENTUAL", percentualFormatado)
            intent.putExtra("SITUACAO", situacao)
            startActivity(intent)
        }
    }
}