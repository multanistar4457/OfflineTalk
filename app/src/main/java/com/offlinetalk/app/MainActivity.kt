package com.offlinetalk.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { OfflineTalkApp() }
    }
}

@Composable
fun OfflineTalkApp() {
    val navy = Color(0xFF081426)
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF48B5FF),
            background = navy,
            surface = Color(0xFF14243A)
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = navy) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text("Offline Talk", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Connect nearby. Talk without mobile data.", color = Color(0xFFB8C7D9))
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF14243A))) {
                        Column(Modifier.fillMaxWidth().padding(18.dp)) {
                            Text("Connection status", color = Color.White, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text("Not connected", color = Color(0xFFFFD180))
                            Text(
                                "Nearby device discovery and secure peer connection are the next implementation step.",
                                color = Color(0xFFB8C7D9)
                            )
                        }
                    }
                }
                item {
                    Text("Communication", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    FeatureCard("Messages", "Offline text chat between connected nearby phones.")
                    FeatureCard("Voice calls", "Live voice communication over a direct nearby connection.")
                    FeatureCard("City-wide reach", "Requires a chain of relay devices or dedicated infrastructure; a phone app alone cannot cover an entire city.")
                }
                item {
                    Text(
                        "Prototype 0.1.0 • Internet and SIM are not used by this starter screen.",
                        color = Color(0xFF8FA4BA),
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(title: String, detail: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF14243A))
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(detail, color = Color(0xFFB8C7D9))
        }
    }
}
