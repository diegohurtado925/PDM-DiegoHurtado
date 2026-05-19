package com.dbhr.lab4.ui

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dbhr.lab4.model.Task
import com.dbhr.lab4.viewmodel.GeneralViewModel

@Composable
fun TODOScreen(viewModel: GeneralViewModel) {
    val tasks by viewModel.tasks.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Laboratorio 4: Lista de Tareas",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val nuevaTarea = Task(
                id = tasks.size + 1,
                title = "Tarea #${tasks.size + 1}",
                description = "Descripción de prueba para el laboratorio"
            )
            viewModel.addTask(nuevaTarea)
        }) {
            Text("Añadir")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Total de tareas guardadas: ${tasks.size}",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        tasks.forEach { task ->
            Log.d("Task", task.toString())


            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .padding(horizontal = 16.dp)
                    .height(100.dp)
                    .padding(vertical = 8.dp)
            ) {
                Text(
                    text = "ID: ${task.id} - ${task.title}",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = 4.dp)
                )

            }

        }
    }
}