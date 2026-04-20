package com.example.twiga_dailyyoughurts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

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
        //intents
        val sign_in = findViewById<Button>(R.id.signin)
        val sign_up = findViewById<Button>(R.id.signup)
        val about_Us = findViewById<Button>(R.id.AboutUs)

        //find the recycler view and the progressbar by their IDS
        val progressBar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview)

        //set the URL
        val url = "https://martintwiga.alwaysdata.net/api/get_products_details"

        //Access API helper
        val helper = ApiHelper(this)

        //pass the recyclerview,url and progressbar to the load products
        helper.loadProducts(url,recyclerView,progressBar)

        //functionalities
        sign_in.setOnClickListener {
            val intent = Intent(applicationContext, SignIn::class.java)
            startActivity(intent)
        }
        sign_up.setOnClickListener {
            val intent = Intent(applicationContext, SignUp::class.java)
            startActivity(intent)
        }
        about_Us.setOnClickListener {
            val intent = Intent(this, AboutUs::class.java)
            startActivity(intent)
        }
    }

}