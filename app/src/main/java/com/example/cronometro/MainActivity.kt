package com.example.cronometro

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private var segundos = 0
    private var execucao = false
    private var estavaEmexecucao = false
    private lateinit var visorDoTempo: TextView
    private lateinit var btSegundaTela: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        visorDoTempo = findViewById(R.id.time_view)
        btSegundaTela = findViewById(R.id.bt_segunda_tela)

        btSegundaTela.setOnClickListener {
            IrparaSegundaTela()
        }

        runTimer()
    }
    override fun onStop(){
        super.onStop()
        estavaEmexecucao = execucao
        execucao = false
    }

    override fun onStart() {
        super.onStart()
        if(estavaEmexecucao){
            execucao = true
        }
    }

    override fun onPause() {
        super.onPause()
        estavaEmexecucao = execucao
        execucao = false
    }
    override fun onResume(){
        super.onResume()
        execucao = true
    }

    private fun IrparaSegundaTela() {
        val segundaTela = Intent(this, MainActivity2::class.java)
        startActivity(segundaTela)
    }

    private fun atualizarVisor() {
        val horas = segundos / 3600
        val minutos = (segundos % 3600) / 60
        val segs = segundos % 60
        val tempo = String.format(Locale.getDefault(), "%d:%02d:%02d", horas, minutos, segs)
        visorDoTempo.text = tempo
    }

    fun onClickStart(view: View) { execucao = true }
    fun onClickStop(view: View) { execucao = false }
    fun onClickReset(view: View) { execucao = false; segundos = 0; atualizarVisor() }

    private fun runTimer() {
        val agendador = Handler(Looper.getMainLooper())
        agendador.post(object : Runnable {
            override fun run() {
                if (execucao) segundos++
                atualizarVisor()
                agendador.postDelayed(this, 1000)
            }
        })
    }
}
