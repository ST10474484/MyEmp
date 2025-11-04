package com.example.myemp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myemp.ui.theme.MyEmpTheme

class AboutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Top
            ) {
                Text("About Empowering the Nation", fontSize = 24.sp)
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    "Empowering the Nation is a South African skills training SME founded by Precious Radebe. " +
                            "We aim to uplift communities through quality app and web development training, empowering students " +
                            "with digital and entrepreneurial skills."
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = {
                    finish()
                }) {
                    Text("Back")
                }
            }
        }
    }
}

