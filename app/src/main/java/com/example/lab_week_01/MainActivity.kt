package com.example.lab_week_01

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val nameSubmit = findViewById<Button>(R.id.name_submit)
        val nameInput = findViewById<TextInputEditText>(R.id.name_input)
        val studentNumberInput = findViewById<TextInputEditText>(R.id.student_number_input)

        nameSubmit.setOnClickListener {
            val enteredName = nameInput.text.toString().trim()
            val enteredStudentNumber = studentNumberInput.text.toString().trim()

            if (enteredName.isEmpty()) {
                val toast = Toast.makeText(this, getString(R.string.name_empty), Toast.LENGTH_LONG)
                toast.setGravity(Gravity.CENTER, 0, 0)
                toast.show()
            } else if (enteredStudentNumber.length != 11) {
                val toast = Toast.makeText(this, "Student number has to be 11 digits long", Toast.LENGTH_LONG)
                toast.setGravity(Gravity.CENTER, 0, 0)
                toast.show()
            } else {
                nameDisplay.text = "${getString(R.string.name_greet)} ${enteredName} \n" +
                        "NIM: ${enteredStudentNumber}"
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_layout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}