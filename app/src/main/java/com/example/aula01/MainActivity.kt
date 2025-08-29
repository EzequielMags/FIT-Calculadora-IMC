package com.example.aula01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aula01.ui.theme.NewTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NewTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = colorResource(id = R.color.blueBackground)
                   // color = colorResource(id = R.color.azul_corporativo)
                ) {
                    CalculadoraIMCScreen()
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun CalculadoraIMCScreen() {
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //Dentro da Column inserir:
        Text(
            text = "Calculadora de IMC",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp),
            color = colorResource(id = R.color.white)
        )
        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)",
                color = colorResource(id = R.color.white)) },

            modifier = Modifier.fillMaxWidth(),

        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m)",
                color = colorResource(id = R.color.white))  },
            modifier = Modifier.fillMaxWidth(),
        )

        Button(
            onClick = {
                if (peso.isNotEmpty() && altura.isNotEmpty()) {
                    val imc = peso.toFloat() / (altura.toFloat() * altura.toFloat())
                    resultado = "Seu IMC: %.2f \n%s".format(imc, classificarIMC(imc))
                } else {
                    resultado = "Preencha todos os campos!"
                }
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Calcular IMC" )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = resultado,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = colorResource(id = R.color.white)
        )
    }
}

private fun classificarIMC(imc: Float): String {
    return when {
        imc < 18.5 -> "Ta magrelão pia (abaixo do peso)"
        imc < 24.9 -> "tu ta tranks (peso ideal)"
        imc < 29.9 -> "tais com uns pneuzinhos (um pouco acima do peso)"
        imc < 34.9 -> "vixx cuidado ai paizão, ta gordo em "
        imc < 39.9 -> "maano, ta aumentando mais"
        else -> "....... ta gordão pia"
    }
}

@Composable
fun PreviewCalculadoraIMC() {
    NewTheme {
        CalculadoraIMCScreen()
    }
}

