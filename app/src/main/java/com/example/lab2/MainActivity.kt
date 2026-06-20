package com.example.lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Label
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2.ui.theme.Lab2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BMIScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BMIScreen(modifier: Modifier = Modifier) {
    var weightText by remember { mutableStateOf("") }
    var heightText by remember { mutableStateOf("") }
    var bmi by remember { mutableStateOf(0.0) }
    var weightError by remember { mutableStateOf(false) }
    var heightError by remember { mutableStateOf(false) }

    val weightLabel = "น้ำหนัก (kg)"
    val heightLabel = "ส่วนสูง (cm)"

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "BMI", fontWeight = FontWeight.ExtraBold, fontSize = 32.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)

        Text(text = weightLabel, fontSize = 20.sp, modifier = Modifier.fillMaxWidth().padding(start = 10.dp, top = 10.dp))
        OutlinedTextField(
            value = weightText,
            onValueChange = { 
                weightText = it
                weightError = false 
            },
            label = { Text("กรุณากรอกน้ำหนัก") },
            modifier = Modifier.fillMaxWidth(),
            isError = weightError,
            supportingText = { if (weightError) Text("กรุณากรอกตัวเลขที่ถูกต้อง") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Text(text = heightLabel, fontSize = 20.sp, modifier = Modifier.fillMaxWidth().padding(top = 10.dp, start = 10.dp))
        OutlinedTextField(
            value = heightText,
            onValueChange = { 
                heightText = it
                heightError = false
            },
            label = { Text("กรุณากรอกส่วนสูง") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 15.dp),
            isError = heightError,
            supportingText = { if (heightError) Text("กรุณากรอกตัวเลขที่ถูกต้อง") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Button(
            onClick = {
                val weightDouble = weightText.toDoubleOrNull() ?: 0.0
                val heightDouble = heightText.toDoubleOrNull() ?: 0.0
                
                weightError = weightDouble <= 0
                heightError = heightDouble <= 0

                if (!weightError && !heightError) {
                    bmi = calculateBMI(weightDouble, heightDouble)
                } else {
                    bmi = 0.0
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7)),
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp)
        ) {
            Text("คำนวณ BMI", fontSize = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 5.dp, bottom = 5.dp))
        }

        if (bmi > 0) {
            Text(
                text = "BMI: ${String.format("%.2f", bmi)}\nเกณฑ์: ${getBMICategory(bmi)}",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF673AB7),
                lineHeight = 40.sp,
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                textAlign = TextAlign.Center
            )
        } /*else {
            Text(
                text = "รอผลลัพธ์",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF673AB7),
                lineHeight = 40.sp,
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                textAlign = TextAlign.Center
            )
        }*/
    }

}


fun calculateBMI(weight: Double, heightCm: Double): Double {
    val heightM = heightCm / 100
    return weight / (heightM * heightM)
}
fun getBMICategory(bmi: Double): String = when {
    bmi < 18.5 -> "น้ำหนักน้อย"
    bmi < 23.0 -> "ปกติ"
    bmi < 25.0 -> "น้ำหนักเกิน"
    bmi < 30.0 -> "อ้วนระดับ 1"
    else -> "อ้วนระดับ 2"
}

