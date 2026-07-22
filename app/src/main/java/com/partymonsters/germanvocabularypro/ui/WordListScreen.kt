package com.partymonsters.germanvocabularypro.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.partymonsters.germanvocabularypro.viewmodel.WordViewModel
import androidx.navigation.NavController

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.layout.padding

@Composable
fun WordListScreen(
    viewModel: WordViewModel,
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val words by viewModel.allWords.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("add_word")
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add word"
                )
            }
        }
    ) { innerPadding ->

        if (words.isEmpty()) {
            Box(
                modifier = modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No words yet")
            }
        } else {
            LazyColumn(
                modifier = modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                items(words) { word ->
                    Text(
                        text = "${word.germanWord} — ${word.translation}"
                    )
                }
            }
        }
    }
}