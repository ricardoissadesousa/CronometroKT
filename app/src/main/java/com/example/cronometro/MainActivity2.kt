package com.example.cronometro

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {

    private var segundos = 0
    private var rodando = false
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main2)

        val texto = findViewById<TextView>(R.id.textView2)
        val botaoIniciar = findViewById<Button>(R.id.button3)
        val botaoParar = findViewById<Button>(R.id.button4)


        botaoIniciar.setOnClickListener {
            rodando = true
            handler.post(object : Runnable {
                override fun run() {
                    if (rodando) {
                        segundos++
                        texto.text = "Segundos: $segundos"
                        handler.postDelayed(this, 1000)
                    }
                }
            })
        }


        botaoParar.setOnClickListener {
            rodando = false
        }
    }
}
