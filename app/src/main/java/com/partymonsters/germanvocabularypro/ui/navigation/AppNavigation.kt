package com.partymonsters.germanvocabularypro.ui.navigation
import com.partymonsters.germanvocabularypro.ui.WordListScreen
import com.partymonsters.germanvocabularypro.ui.AddWordScreen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.partymonsters.germanvocabularypro.ui.WordListScreen
import com.partymonsters.germanvocabularypro.viewmodel.WordViewModel


@Composable
fun AppNavigation(
    viewModel: WordViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "word_list",
        modifier = modifier
    ) {
        composable("word_list") {
            WordListScreen(
                viewModel = viewModel,
                navController = navController
            )


        }

        composable("add_word"){
            AddWordScreen(
                viewModel = viewModel,
                navController = navController

            )

        }

    }
}