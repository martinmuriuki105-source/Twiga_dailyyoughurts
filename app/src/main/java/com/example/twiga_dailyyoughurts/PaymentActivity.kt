package com.example.twiga_dailyyoughurts

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
     // step 1 :retrieve extras data from the intent
     val name = intent.getStringExtra("product_name")
     val cost = intent.getIntExtra("product_cost",0)
     val photo = intent.getStringExtra("product_photo")
     //step2:find views by IDS
     val txtName : TextView = findViewById(R.id.txtProductName)
     val txtCost : TextView = findViewById(R.id.txtProductCost)
     val image : ImageView = findViewById(R.id.imgProductPayment)
     val btnPay : Button = findViewById(R.id.pay)
     val edtPhone : EditText = findViewById(R.id.phone)
        //step 3: update the UI with the data passed via the intent
        txtName.text = name
        txtCost.text = "KSH $cost"
        //step4:load the image using glide
        val imageUrl = "https://malombeswala.alwaysdata.net/static/images/$photo"
        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .into(image)
            //step 5: button logic(setOnClickListener)
        btnPay.setOnClickListener {
            //accessing the endpoint
            val api = "https://martintwiga.alwaysdata.net/api/mpesa_payment"
            //extract values of the phone from the edit text
            val phone = edtPhone.text.toString().trim()
            //create a data object using RequestParams
            val data = RequestParams()
            data.put("phone",phone)//value is coming from the edit text
            data.put("amount",cost)//the cost is from the data passed via the intent
            //access api helper
            val helper = ApiHelper(this)
            helper.post(api,data)//use post function from API helper
        }
    }
}