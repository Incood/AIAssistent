package com.example.aiassistant.presentation.screens.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.example.aiassistant.navigation.Routes

@Composable
fun CreateChatDialog(
    navController: NavController,
    onDismiss: () -> Unit,
    onCreate: (String) -> Unit
) {
    var chatTitle by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Create New Chat",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                OutlinedTextField(
                    value = chatTitle,
                    onValueChange = {
                        chatTitle = it
                        isError = false
                    },
                    label = { Text("Chat Title") },
                    placeholder = { Text("Enter chat name...") },
                    isError = isError,
                    supportingText = {
                        if (isError) {
                            Text("Title cannot be empty")
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = {
                            if (chatTitle.isNotBlank()) {
                                onCreate(chatTitle)
                                onDismiss()
                            } else {
                                isError = true
                            }
                        },
                        enabled = chatTitle.isNotBlank()
                    ) {
                        Text("Create")
                    }
                }
            }
        }
    }
}