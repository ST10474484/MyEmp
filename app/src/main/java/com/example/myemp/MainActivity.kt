package com.example.myemp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myemp.ui.theme.MyEmpTheme
import kotlin.jvm.java
import kotlin.reflect.KClass




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            setContent {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "Welcome to Empowering the Nation", fontSize = 22.sp)
                    Spacer(modifier = Modifier.height(20.dp))

                    Button(onClick = {
                        startActivity(Intent(this@MainActivity, FeeCalculatorActivity::class.java))
                    }) {
                        Text("Fee Calculator")
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(onClick = {
                        startActivity(Intent(this@MainActivity, AboutActivity::class.java))
                    }) {
                        Text("About Us")
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(onClick = {
                        startActivity(Intent(this@MainActivity, GalleryActivity::class.java))
                    }) {
                        Text("Gallery")
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(onClick = {
                        startActivity(Intent(this@MainActivity, OrderActivity::class.java))
                    }) {
                        Text("Order")
                    }
                }

            }
        }
    }
}
