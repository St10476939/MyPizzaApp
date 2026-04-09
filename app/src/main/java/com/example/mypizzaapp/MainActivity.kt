package com.example.mypizzaapp

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val txtTotal = findViewById<TextView>(R.id.txtTotal)
        val btnCompute = findViewById<Button>(R.id.btnCompute)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val cbCheese = findViewById<CheckBox>(R.id.cbCheese)
        val cbOlive = findViewById<CheckBox>(R.id.cbOlive)
        val rbSmall = findViewById<RadioButton>(R.id.rbSmall)
        val rbMedium = findViewById<RadioButton>(R.id.rbMedium)
        val rbLarge = findViewById<RadioButton>(R.id.rbLarge)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)

        btnCompute.setOnClickListener {

            var total = 0.0

            when (radioGroup.checkedRadioButtonId) {
                R.id.rbSmall -> total += 55.99
                R.id.rbMedium -> total += 89.99
                R.id.rbLarge -> total += 119.99
                else -> {
                    Toast.makeText(this, "Please select a pizza size", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            if (cbCheese.isChecked) {
                total += 5.50
            }

            if (cbOlive.isChecked) {
                total += 3.50
            }

            txtTotal.text = "Total: R%.2f".format(total)
        }

        btnClear.setOnClickListener {

            radioGroup.clearCheck()

            cbCheese.isChecked = false
            cbOlive.isChecked = false

            txtTotal.text = "Total: R0.00"
        }
    }
}



























