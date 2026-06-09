package com.example.practice1on

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {


    lateinit var etFirstName: EditText
    lateinit var etLastName: EditText
    lateinit var etEmail: EditText
    lateinit var tvFirstName: TextView
    lateinit var tvLastName: TextView
    lateinit var tvEmail: TextView
    lateinit var btnRegister: Button






    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)



        etFirstName=findViewById(R.id.etFirstName)
        etLastName= findViewById(R.id.etLastName)
        etEmail= findViewById(R.id.etEmail)
        tvFirstName= findViewById(R.id.tvFirstName)
        tvLastName= findViewById(R.id.tvLastName)
        tvEmail= findViewById(R.id.tvEmail)
        btnRegister= findViewById(R.id.btnRegister)



        btnRegister.setOnClickListener {

            tvFirstName.setText("First Name: " + etFirstName.getText().toString())
            tvLastName.setText("Last Name: " + etLastName.getText().toString())
            tvEmail.setText("Email: " + etEmail.getText().toString())

        }


        









        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}