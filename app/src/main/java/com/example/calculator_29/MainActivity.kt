package com.example.calculator_29

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var current = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var result = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        display = findViewById(R.id.txtDisplay)

        // ปุ่ม 0-9
        val numberButtons = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9,
        )
        // กำหนด event ให้ปุ่มตัวเลขทั้งหมด
        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener {
                numberClick((it as Button).text.toString())
            }
        }

        // เชื่อมปุ่มคำนวน
        findViewById<Button>(R.id.btnplus).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btnmultiply).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnObelus).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }
        findViewById<Button>(R.id.btnDEL).setOnClickListener { Backspace() }

        // เชื่อมปุ่มพิเศษ = AC DEL . ±
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnAC).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btndot).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnPlusminus).setOnClickListener { toggleSign() }

    }

    // เมื่อกดปุ่มตัวเลข
    private fun numberClick(value: String) {
        if (isNewOperation) {
            current = ""
            isNewOperation = false
        }
        current += value
        display.text = current
    }

    // เมื่อกดปุ่มตัวดำเนินการ (+ - * / %)
    private fun operatorClicked(op: String) {
        if (current.isNotEmpty()) {
            firstNumber = current.toDouble()
            operator = op
            isNewOperation = true
        }
    }

    // คำนวณผลลัพธ์
    private fun calculateResult() {
        if (current.isNotEmpty()) {
            secondNumber = current.toDouble()
            result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber/secondNumber else Double.NaN
                "%" -> if (secondNumber != 0.0) firstNumber % secondNumber else Double.NaN
                else -> 0.0
            }
            display.text = if (result.isNaN()) "Connot divide by zero" else result.toString()
            current = result.toString()
            isNewOperation = true
        }
    }
    // ฟังก์ชั่นของปุ่ม AC (All Clear)
    private fun clearAll(){
        current = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        isNewOperation = true
        display.text = "0"
    }
    //ฟังก์ชั่นเพิ่ม dot
    private fun addDot(){
        if(!current.contains(".")){
            if (current.isEmpty()) current = "0" //ถ้ายังไม่มีเลย ให้ขึ้นต้นด้วย 0
            current += "."
            display.text = current
        }
    }
    // ฟังก์ชั่นของปุ่ม toggle sign สลับคำ
    private fun toggleSign(){
        if (current.isNotEmpty() && current != "0") {
            current = if (current.startsWith("-")) {
                current.substring(1)
            } else {
                "-$current"
            }
            display.text = current
        }
    }
    //ฟังก์ชันปุ่มลบทีละตัว
    private fun Backspace(){
        //ถ้าจอกำลังแสดงผลลัพย์อยู่ จะไม่ให้ลบทีละตัว
        if (isNewOperation) return

        if (current.isNotEmpty()) {
            current = current.dropLast(1) //ตัดตัวสุดท้ายออก 1 ตัว

            if (current == "-" || current == "") {
                current = ""
                display.text = "0"
            } else {
                display.text = current
            }
        }
    }
}