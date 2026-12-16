package com.nihaldhara.todoapp.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun FilterChip(selected: Boolean, onClick: () -> Unit, label: String) {
    Button(
        onClick = {
            onClick()
        },
        colors = if(selected) ButtonDefaults.buttonColors(containerColor = Color.Gray) else ButtonDefaults.buttonColors()) {
        Text(label)
    }
}