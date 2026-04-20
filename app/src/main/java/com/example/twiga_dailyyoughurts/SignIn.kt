package com.example.twiga_dailyyoughurts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignIn : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val username = findViewById<EditText>(R.id.username)
        val password = findViewById<EditText>(R.id.password)
        val signin = findViewById<Button>(R.id.sign_in)
        val signup_account = findViewById<TextView>(R.id.signup_acc)

        signup_account.setOnClickListener {
            val intent = Intent(applicationContext, SignUp::class.java)
            startActivity(intent)
        }
        signin.setOnClickListener {
            //set the endpoint
            val api = "https://malombeswala.alwaysdata.net/api/signin"
            //create a new object of RequestParams by adding the text from textView
            val data = RequestParams()
            data.put("username", username.text.toString())
            data.put("password", password.text.toString())
            //Access the api helper
            val helper = ApiHelper(this)
            //send the data and api to the helper(post_login function)
            helper.post_login(api,data)
        }
    }
}