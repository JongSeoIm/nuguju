package com.nuguju.kiosk.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nuguju.kiosk.R
import com.nuguju.kiosk.ui.order.MainActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        findViewById<android.view.View>(R.id.goOrder).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}
