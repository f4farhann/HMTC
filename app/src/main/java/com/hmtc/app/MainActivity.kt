package com.hmtc.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.hmtc.app.ui.main.MainHealthcareApp
import com.hmtc.app.ui.theme.HmtcTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HmtcTheme {
                MainHealthcareApp()
            }
        }
    }
}
