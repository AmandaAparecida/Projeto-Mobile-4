package com.amanda.atv4

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Log.d("Lifecycle", "onCreate: Activity criada.")
    }
    override fun onStart() {
        super.onStart()

        val d = Log.d("Lifecycle", "onStart: Activity visivel.");
    }
    override fun onResume() {
        super.onResume()

        Log.d("Lifecycle", "onResume: A tela ganhou foco. Interação")
    }
    override fun onPause() {
        super.onPause()

        Log.d("Lifecycle", "onPause: A activity perdeu o foco.")
    }

    override fun onRestart() {
        super.onRestart()

        Log.d("Lifecycle", "onRestart: A activity está sendo reinicia")
    }
    override fun onDestroy() {
        super.onDestroy()

        Log.d("Lifecycle", "onDestroy: A activity foi destruída.")
    }
}