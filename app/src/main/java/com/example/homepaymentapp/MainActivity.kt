package com.example.homepaymentapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.homepaymentapp.ui.theme.HomePaymentAppTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            HomePaymentAppTheme {
                Log.d("InvoiceTag", "MainActivity::MyComposeAppTheme call")
                AppScreenSelect()
                //AppContent()
            }
        }
    }

}

