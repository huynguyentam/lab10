package com.example.inventory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inventory.presentation.HomeScreen
import com.example.inventory.presentation.ItemEntryScreen
import com.example.inventory.ui.theme.InventoryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InventoryTheme {
                var isAddingItem by remember { mutableStateOf(false) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    floatingActionButton = {
                        if (!isAddingItem) {
                            FloatingActionButton(
                                onClick = { isAddingItem = true },
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Item")
                            }
                        }
                    }
                ) { innerPadding ->

                    Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {

                        Column(modifier = Modifier.fillMaxSize()) {
                            if (isAddingItem) {
                                ItemEntryScreen(
                                    navigateBack = { isAddingItem = false }
                                )
                            } else {
                                HomeScreen()
                            }
                        }

                        Text(
                            text = "Developed by Nguyen Dang Khoa",
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 16.dp),
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color.Gray,
                                fontWeight = FontWeight.Medium,
                                fontSize = 14.sp
                            )
                        )
                    }
                }
            }
        }
    }
}