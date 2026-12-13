package com.quicktask.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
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
        setContent { QuickTaskApp() }
    }
}

@Composable
fun QuickTaskApp() {
    var task by remember { mutableStateOf("") }
    var tasks by remember { mutableStateOf(listOf<String>()) }
    var completed by remember { mutableStateOf(setOf<Int>()) }

    val purple = Color(0xFF7655E8)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF6F4FC))
                .padding(20.dp)
        ) {
            Text("QUICK TASK", fontSize = 28.sp, color = purple)
            Text("Organize your day", color = Color.Gray)

            Spacer(Modifier.height(25.dp))

            OutlinedTextField(
                value = task,
                onValueChange = { task = it },
                label = { Text("New task") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(10.dp))

            Button(
                onClick = {
                    if (task.isNotBlank()) {
                        tasks = tasks + task
                        task = ""
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = purple
                )
            ) {
                Text("ADD TASK")
            }

            Spacer(Modifier.height(25.dp))

            Text("My tasks", fontSize = 22.sp, color = Color.DarkGray)

            Spacer(Modifier.height(10.dp))

            LazyColumn {
                itemsIndexed(tasks) { index, item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .background(
                                Color.White,
                                RoundedCornerShape(14.dp)
                            )
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = index in completed,
                            onCheckedChange = {
                                completed = if (it)
                                    completed + index
                                else completed - index
                            }
                        )
                        Text(
                            item,
                            modifier = Modifier.weight(1f),
                            color = if (index in completed)
                                Color.Gray else Color.Black
                        )
                        TextButton(onClick = {
                            tasks = tasks.filterIndexed { i, _ -> i != index }
                            completed = emptySet()
                        }) {
                            Text("Delete", color = Color.Red)
                        }
                    }
                }
            }
        }
    }
}