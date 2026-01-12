package com.geeks.counterm5.presentation

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.geeks.counterm5.R
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: CounterViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvCount = findViewById<TextView>(R.id.tvCount)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val btnReset = findViewById<Button>(R.id.btnReset)

        tvCount.text = viewModel.getCount().count.toString()

        btnPlus.setOnClickListener {
            tvCount.text = viewModel.increment().count.toString()
        }

        btnMinus.setOnClickListener {
            tvCount.text = viewModel.decrement().count.toString()
        }

        btnReset.setOnClickListener {
            tvCount.text = viewModel.reset().count.toString()
        }
    }
}
