package com.myanmaraistudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudioHome()
        }
    }
}

@Composable
fun StudioHome() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("MYANMAR AI STUDIO", fontSize = 26.sp)
            Spacer(modifier = Modifier.height(25.dp))
            Button(onClick = {}) {
                Text("မြန်မာ AI အသံ")
            }
            Button(onClick = {}) {
                Text("AI Video")
            }
            Button(onClick = {}) {
                Text("AI Image")
            }
        }
    }
}
