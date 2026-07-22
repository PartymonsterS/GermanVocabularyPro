package com.partymonsters.germanvocabularypro.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.navigation.NavController
import com.partymonsters.germanvocabularypro.viewmodel.WordViewModel
import com.partymonsters.germanvocabularypro.data.local.entity.WordEntity

@Composable

fun AddWordScreen(
    modifier: Modifier = Modifier,
    viewModel: WordViewModel,
    navController: NavController,
) {
    var germanWord by remember {
        mutableStateOf("")
    }
    var translation by remember {
        mutableStateOf("")
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(

            value = germanWord,
            onValueChange = { newValue ->
                germanWord = newValue
            },
            label = {
                Text("German word")
            },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(

            value = translation,
            onValueChange = { newValue ->
                translation = newValue
            },
            label = {
                Text("Translation")
            },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (germanWord.isNotBlank() && translation.isNotBlank()) {
                    val word = WordEntity(
                        germanWord = germanWord.trim(),
                        translation = translation.trim()
                    )

                    viewModel.insertWord(word)
                    navController.popBackStack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save")
        }
    }

}