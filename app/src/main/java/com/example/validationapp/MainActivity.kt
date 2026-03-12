package com.example.validationapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val usernameField = findViewById<EditText>(R.id.editUsername)
        val idField = findViewById<EditText>(R.id.editID)
        val validateButton = findViewById<Button>(R.id.btnValidate)

        validateButton.setOnClickListener {

            val username = usernameField.text.toString()
            val id = idField.text.toString()


            if (username.isEmpty() || id.isEmpty()) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val namePattern = Regex("^[A-Za-z]+$")
            if (!namePattern.matches(username)) {
                Toast.makeText(this, "Username should contain only alphabets", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val idPattern = Regex("^\\d{4}$")
            if (!idPattern.matches(id)) {
                Toast.makeText(this, "ID must be a 4-digit number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful", Toast.LENGTH_SHORT).show()
        }
    }
}