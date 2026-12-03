
package com.jarvis.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JarvisScreen()
        }
    }
}

@Composable
fun JarvisScreen() {
    var listening by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF07111F)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "J.A.R.V.I.S",
            color = Color.Cyan,
            fontSize = 34.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            "Your AI Assistant",
            color = Color.White,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(50.dp))

        Button(
            onClick = { listening = !listening },
            modifier = Modifier.size(150.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF087E9C)
            )
        ) {
            Text(
                if (listening) "STOP" else "TALK",
                fontSize = 24.sp
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            if (listening) "Listening..." else "Tap to Talk",
            color = Color.Cyan
        )
    }
}
