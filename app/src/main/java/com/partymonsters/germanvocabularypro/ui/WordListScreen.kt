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

@Composable
fun WordListScreen(
    viewModel: WordViewModel,
    modifier: Modifier = Modifier
) {
    val words by viewModel.allWords.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )

    if (words.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("No words yet")
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize()
        ) {
            items(words) { word ->
                Text(
                    text = "${word.germanWord} — ${word.translation}"
                )
            }
        }
    }
}