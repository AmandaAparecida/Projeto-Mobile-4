package com.amanda.atv4

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Log.d("Lifecycle", "onCreate: Activity criada.")
    }
    override fun onStart() {
        super.onStart()

        val d = Log.d("Lifecycle", "onStart: Activity5 está visivel.");
    }
    override fun onResume() {
        super.onResume()

        Log.d("Lifecycle", "onResume: A tela 2 ganhou foco. Interação")
    }
    override fun onPause() {
        super.onPause()

        Log.d("Lifecycle", "onPause: A activity 2 perdeu o foco.")
    }

    override fun onRestart() {
        super.onRestart()

        Log.d("Lifecycle", "onRestart: A activity2 está sendo reinicia")
    }
    override fun onDestroy() {
        super.onDestroy()

        Log.d("Lifecycle", "onDestroy: A activity foi destruída.")
    }
}