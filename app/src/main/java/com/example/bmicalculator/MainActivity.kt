package com.example.bmicalculator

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
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.bmicalculator.ui.theme.BMICalculatorTheme
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BMICalculatorTheme {
                BMIApp()
            }
        }
    }
}

@Composable
fun BMIApp() {
    var weightText by remember { mutableStateOf("") }
    var heightText by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("") }
    var diagnosisImage by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = weightText,
            onValueChange = { weightText = it },
            label = { Text("Type your weight in KG") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = heightText,
            onValueChange = { heightText = it },
            label = { Text("Type your height in M") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val weight = weightText.toDoubleOrNull()
                val height = heightText.toDoubleOrNull()

                if (weight == null || height == null || height <= 0.0) {
                    resultText = "Invalid input"
                    diagnosisImage = null
                } else {
                    val bmi = BMICalculator(weight, height)

                    val diagnosis = when {
                        bmi < 18.5 -> {
                            diagnosisImage = R.drawable.underweight
                            "underweight.jpeg"
                        }
                        bmi < 25.0 -> {
                            diagnosisImage = R.drawable.healthy
                            "healthy.jpeg"
                        }
                        bmi < 30.0 -> {
                            diagnosisImage = R.drawable.overweight
                            "overweight.jpeg"
                        }
                        else -> {
                            diagnosisImage = R.drawable.obesity
                            "obesity.jpeg"
                        }
                    }

                    resultText = "BMI = %.2f\n%s".format(bmi, diagnosis)
                }
            },
            modifier = Modifier.width(180.dp)
        ) {
            Text("Calculate my BMI")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = resultText,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        diagnosisImage?.let { imageRes ->
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = "Diagnosis image",
                modifier = Modifier
                    .width(150.dp)
                    .height(150.dp)
            )
        }
    }
}

fun BMICalculator(weight: Double, height: Double): Double {
    return weight / (height * height)
}