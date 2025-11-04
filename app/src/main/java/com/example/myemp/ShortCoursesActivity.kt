package com.example.myemp

import android.os.Bundle
import android.widget.Toast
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

class ShortCoursesActivity : ComponentActivity() {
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
                Text("Short Courses", fontSize = 24.sp)
                Spacer(modifier = Modifier.height(16.dp))

                Text("Base cost: R750 per course")
                Text("Discount: 5% for 3 or more courses")

                Spacer(modifier = Modifier.height(16.dp))

                Button(onClick = {
                    Toast.makeText(this@ShortCoursesActivity, "Short course calculation coming soon", Toast.LENGTH_SHORT).show()
                }) {
                    Text("Calculate Fee")
                }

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

