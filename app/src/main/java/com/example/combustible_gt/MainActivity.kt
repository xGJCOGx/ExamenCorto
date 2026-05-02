package com.example.combustible_gt

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.combustible_gt.model.Combustible
import com.example.combustible_gt.ui.theme.Combustible_GTTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Combustible_GTTheme {

                PantallaCombustible()
            }
        }
    }
}

@Composable
fun PantallaCombustible(modifier: Modifier = Modifier){

    var TipoCombustible by remember { mutableStateOf("") }
    var galones by remember { mutableStateOf("") }
    var precioPorGalon by remember { mutableStateOf("") }
    var montoTotal by remember {
        derivedStateOf {
            val precio = precioPorGalon.toDoubleOrNull() ?: 0.0
            val galones = galones.toDoubleOrNull() ?: 0.0
            precio * galones
        }
        mutableStateOf("") }
    val CombustibleList = remember { mutableStateListOf<Combustible>() }
    val context = LocalContext.current //Para la base de datos

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Control de Combustible", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = TipoCombustible,
            onValueChange = { TipoCombustible = it },
            label = { Text("Tipo del Combustible") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = galones,
            onValueChange = { galones = it },
            label = { Text("Cantidad de galones") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = precioPorGalon,
            onValueChange = { precioPorGalon = it },
            label = { Text("Precio del Galón") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (TipoCombustible.isNotBlank() && galones.isNotBlank() && precioPorGalon.isNotBlank()) {
            CombustibleList.add(Combustible(TipoCombustible, galones.toInt(), precioPorGalon.toDouble(), montoTotal.toDouble()))
                    // Limpiar campos
                    TipoCombustible = ""
                    galones  = ""
                    precioPorGalon = ""
                    Toast.makeText(context, "Combustible guardado con éxito", Toast.LENGTH_SHORT).show()
                }
                else{
                    Toast.makeText(context, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar en Memoria")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Control de combustible:", style = MaterialTheme.typography.titleMedium)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(CombustibleList) { user ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(text = "Tipo Combustible: ${user.tipo}")
                        Text(text = "Galones: ${user.galones}")
                        Text(text = "Precio por galón: ${user.precioPorGalon}")
                        Text(text = "Monto Total: ${user.montoTotal}")
                    }
                }
            }
        }
    }
}