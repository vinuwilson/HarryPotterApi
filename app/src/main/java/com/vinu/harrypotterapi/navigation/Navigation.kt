package com.vinu.harrypotterapi.navigation

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vinu.characterlist.presenter.CharacterList
import com.vinu.characterlist.presenter.CharacterListViewModel

@Composable
fun Navigation() {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomBarNav(
                navController
            )
        }
    ) { paddingValues ->
        NavHost(
            modifier = Modifier
                .padding(paddingValues)
                .consumeWindowInsets(paddingValues),
            navController = navController,
            startDestination = CharacterList
        ) {

            composable<CharacterList> {

                val viewModel = hiltViewModel<CharacterListViewModel>()
                val characterListState = viewModel.characterList.collectAsStateWithLifecycle()

                CharacterList(
                    characterListState = characterListState.value
                ) { searchQuery ->
                    viewModel.onSearch(searchQuery)
                }
            }
        }
    }
}