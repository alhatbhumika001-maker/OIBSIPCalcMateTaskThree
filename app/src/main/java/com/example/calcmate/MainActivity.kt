package com.example.calcmate

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var num1: EditText
    lateinit var num2: EditText
    lateinit var result: TextView

    lateinit var addBtn: Button
    lateinit var subBtn: Button
    lateinit var mulBtn: Button
    lateinit var divBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        num1 = findViewById(R.id.num1)
        num2 = findViewById(R.id.num2)
        result = findViewById(R.id.result)

        addBtn = findViewById(R.id.addBtn)
        subBtn = findViewById(R.id.subBtn)
        mulBtn = findViewById(R.id.mulBtn)
        divBtn = findViewById(R.id.divBtn)

        addBtn.setOnClickListener {
            calculate("+")
        }

        subBtn.setOnClickListener {
            calculate("-")
        }

        mulBtn.setOnClickListener {
            calculate("*")
        }

        divBtn.setOnClickListener {
            calculate("/")
        }
    }

    private fun calculate(op: String) {

        val n1 = num1.text.toString().toDoubleOrNull()
        val n2 = num2.text.toString().toDoubleOrNull()

        if (n1 == null || n2 == null) {
            Toast.makeText(this, "Enter valid numbers", Toast.LENGTH_SHORT).show()
            return
        }

        val res = when (op) {
            "+" -> n1 + n2
            "-" -> n1 - n2
            "*" -> n1 * n2
            "/" -> n1 / n2
            else -> 0.0
        }

        result.text = "Result: $res"
    }
}