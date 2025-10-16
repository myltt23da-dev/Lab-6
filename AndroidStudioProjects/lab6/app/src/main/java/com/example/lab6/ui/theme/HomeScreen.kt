package com.example.lab6.ui.theme

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.database.FirebaseDatabase

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    // URL lấy trong google-services.json → databaseURL
    val databaseUrl = "https://lab6-2b587-default-rtdb.asia-southeast1.firebasedatabase.app/"
    val database = FirebaseDatabase.getInstance(databaseUrl)
    val myRef = database.getReference("message")

    var text by remember { mutableStateOf("") }
    var isSubmitting by remember { mutableStateOf(false) }

    Column(modifier = modifier.padding(16.dp)) {
        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter your data") }
        )

        Button(
            onClick = {
                if (text.isBlank()) return@Button
                isSubmitting = true
                myRef.setValue(text)
                    .addOnSuccessListener {
                        Log.d("HomeScreen", "✅ Data saved: $text")
                        text = ""
                        isSubmitting = false
                    }
                    .addOnFailureListener { e ->
                        Log.e("HomeScreen", "❌ Failed to save", e)
                        isSubmitting = false
                    }
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(if (isSubmitting) "Submitting..." else "Submit")
        }
    }
}
