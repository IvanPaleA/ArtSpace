package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceApp() {
    //recuerda el album
    var step by remember { mutableIntStateOf(1) }

    //cambia los datos segun el paso
    val imageRes = when (step) {
        1 -> R.drawable.album1
        2 -> R.drawable.album2
        else -> R.drawable.album3
    }

    val title = when (step) {
        1 -> "Nadie Sabe Lo Que Va A Pasar Mañana"
        2 -> "YHLQMDLG"
        else -> "Un Verano Sin Ti"
    }

    val artist = when (step) {
        1 -> "Bad Bunny"
        2 -> "Bad Bunny"
        else -> "Bad Bunny"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .padding(10.dp),
            shadowElevation = 8.dp,
            color = Color.White
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier.padding(20.dp),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        //info del album
        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(text = artist, fontSize = 18.sp, color = Color.DarkGray)

            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        //botones
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { if (step > 1) step-- else step = 3 },
                modifier = Modifier.width(130.dp)
            ) {
                Text("Anterior")
            }

            Button(
                onClick = { if (step < 3) step++ else step = 1 },
                modifier = Modifier.width(130.dp)
            ) {
                Text("Siguiente")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ArtPreview() {
    ArtSpaceTheme {
        ArtSpaceApp()
    }
}