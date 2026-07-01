package com.example.listabools

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.DividerDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BooleanAnalyzerScreen()
                }
            }
        }
    }
}

@Composable
fun BooleanAnalyzerScreen() {
    var booleanList by remember { mutableStateOf(listOf<Boolean>()) }
    var showAnalysis by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                booleanList = booleanList + true
                showAnalysis = false
            }) {
                Text("+ True")
            }

            Button(onClick = {
                booleanList = booleanList + false
                showAnalysis = false
            }) {
                Text("+ False")
            }

            Button(
                onClick = { booleanList = emptyList(); showAnalysis = false },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("Limpiar")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Lista actual (${booleanList.size} elementos):", fontWeight = FontWeight.Bold)
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            items(booleanList) { value ->
                Text(
                    text = value.toString().uppercase(),
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }
        }

        Button(
            onClick = { showAnalysis = true },
            modifier = Modifier.fillMaxWidth(),
            enabled = booleanList.isNotEmpty()
        ) {
            Text("Analizar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (showAnalysis) {
            AnalysisCard(booleanList)
        }
    }
}

@Composable
fun AnalysisCard(list: List<Boolean>) {
    val totalCount = list.size

    val trueCount = list.count { it }
    val falseCount = list.count { !it }

    val truePercentage = if (totalCount > 0) (trueCount.toFloat() / totalCount) * 100 else 0f
    val falsePercentage = if (totalCount > 0) (falseCount.toFloat() / totalCount) * 100 else 0f

    val allAreTrue = list.all { it }
    val atLeastOneTrue = list.any { it }
    val noneAreTrue = list.none { it }

    val invertedList = list.map { !it }

    val onlyTrueList = list.filter { it }
    val onlyFalseList = list.filter { !it }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Estadísticas", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                thickness = DividerDefaults.Thickness,
                color = DividerDefaults.color
            )

            Text("• Cantidad TRUE: $trueCount")
            Text("• Cantidad FALSE: $falseCount")
            Text("• Porcentaje TRUE: ${"%.2f".format(truePercentage)}%")
            Text("• Porcentaje FALSE: ${"%.2f".format(falsePercentage)}%")
            Text("• ¿Todos son TRUE?: $allAreTrue")
            Text("• ¿Al menos un TRUE?: $atLeastOneTrue")
            Text("• ¿Ninguno es TRUE?: $noneAreTrue")

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                thickness = DividerDefaults.Thickness,
                color = DividerDefaults.color
            )
            Text("Operaciones sobre la lista:", fontWeight = FontWeight.Bold)
            Text("• Invertidos (NOT): $invertedList")
            Text("• Sólo TRUE: $onlyTrueList")
            Text("• Sólo FALSE: $onlyFalseList")
        }
    }
}