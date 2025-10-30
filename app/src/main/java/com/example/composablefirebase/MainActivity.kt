package com.example.composablefirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composablefirebase.ui.theme.ComposableFirebaseTheme
import com.google.firebase.database.FirebaseDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposableFirebaseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    StudentForm()
                }
            }
        }
    }
}

// CODE MADE BY STEBAN CHOCUE AND JOSE DAVID MONTERO

@Composable
fun StudentForm() {
    var name by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val database = FirebaseDatabase.getInstance().getReference("students")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = grade,
            onValueChange = { grade = it },
            label = { Text("Grade") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            if (name.isBlank() || grade.isBlank()) {
                message = "Please fill all the information 😿"
            } else {
                val studentId = database.push().key ?: return@Button
                val student = mapOf(
                    "id" to studentId,
                    "name" to name,
                    "grade" to grade
                )

                database.child(studentId).setValue(student)
                    .addOnSuccessListener {
                        message = "Student saved successfully! 😺"
                        name = ""
                        grade = ""
                    }
                    .addOnFailureListener {
                        message = "Error: ${it.message}"
                    }
            }
        }) {
            Text("Submit")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (message.isNotEmpty()) {
            Text(text = message, style = MaterialTheme.typography.bodyLarge)
        }
    }
}