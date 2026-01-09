package com.geeks.counterm5.presentation

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.geeks.counterm5.R
import com.geeks.counterm5.di.AppModule

class MainActivity : AppCompatActivity() {

    private val countUseCase = AppModule.countUseCase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvCount = findViewById<TextView>(R.id.tvCount)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val btnReset = findViewById<Button>(R.id.btnReset)

        tvCount.text = countUseCase.getCount().count.toString()

        btnPlus.setOnClickListener {
            tvCount.text = countUseCase.increment().count.toString()
        }

        btnMinus.setOnClickListener {
            tvCount.text = countUseCase.decrement().count.toString()
        }

        btnReset.setOnClickListener {
            tvCount.text = countUseCase.reset().count.toString()
        }
    }
}
