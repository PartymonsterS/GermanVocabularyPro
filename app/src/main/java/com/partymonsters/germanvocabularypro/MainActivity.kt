package com.partymonsters.germanvocabularypro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.partymonsters.germanvocabularypro.data.local.database.AppDatabase
import com.partymonsters.germanvocabularypro.data.local.repository.WordRepository
import com.partymonsters.germanvocabularypro.ui.theme.MyApplicationTheme
import com.partymonsters.germanvocabularypro.viewmodel.WordViewModel
import com.partymonsters.germanvocabularypro.viewmodel.WordViewModelFactory
import com.partymonsters.germanvocabularypro.ui.WordListScreen
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val repository = WordRepository(database.wordDao())

        val wordViewModel = ViewModelProvider(
            this,
            WordViewModelFactory(repository)
        )[WordViewModel::class.java]

        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WordListScreen(
                        viewModel = wordViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}