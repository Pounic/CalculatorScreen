package com.example.alculatorscreen // Pastikan package ini sesuai dengan proyek Anda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContent adalah tempat untuk memanggil UI Composable Anda
        setContent {
            CalculatorScreen() // Memanggil fungsi UI kalkulator
        }
    }
}

// ---- KODE UI KALKULATOR DARI SEBELUMNYA ----

// Warna yang digunakan
val DarkBlue = Color(0xFF2C3E50)
val LightGray = Color(0xFFECF0F1)
val BlueButton = Color(0xFF3498DB)
val RedButton = Color(0xFFE74C3C)
val WhiteText = Color.White

@Composable
fun CalculatorScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LightGray),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .background(Color.White, shape = RoundedCornerShape(16.dp))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Judul
            Text(
                text = "KALKULATOR",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = DarkBlue
            )

            // Layar Display
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(DarkBlue)
                    .padding(16.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = "", // Nantinya diisi dengan angka dari input
                    fontSize = 32.sp,
                    color = WhiteText
                )
            }

            // Baris Tombol 1: 0, 1, 2, 3
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CalculatorButton(symbol = "0", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "1", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "2", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "3", modifier = Modifier.weight(1f))
            }

            // Baris Tombol 2: 4, 5, 6, 7
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CalculatorButton(symbol = "4", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "5", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "6", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "7", modifier = Modifier.weight(1f))
            }

            // Baris Tombol 3: 8, 9, C
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CalculatorButton(symbol = "8", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "9", modifier = Modifier.weight(1f))
                CalculatorButton(
                    symbol = "C",
                    modifier = Modifier.weight(2f), // Tombol C lebih lebar
                    color = RedButton
                )
            }

            // Baris Tombol 4: Operator
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CalculatorButton(symbol = "+", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "-", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "*", modifier = Modifier.weight(1f))
                CalculatorButton(symbol = "/", modifier = Modifier.weight(1f))
            }

            // Tombol Sama Dengan
            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BlueButton)
            ) {
                Text(text = "=", fontSize = 24.sp, color = WhiteText)
            }
        }
    }
}

@Composable
fun CalculatorButton(
    symbol: String,
    modifier: Modifier = Modifier,
    color: Color = BlueButton,
    onClick: () -> Unit = {}
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .size(70.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Text(text = symbol, fontSize = 24.sp, color = WhiteText)
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    CalculatorScreen()
}