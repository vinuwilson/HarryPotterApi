package com.vinu.harrypotterapi.navigation

import androidx.compose.runtime.Composable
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

    NavHost(
        navController = navController,
        startDestination = CharacterList
    ) {

        composable<CharacterList> {

            val viewModel = hiltViewModel<CharacterListViewModel>()
            val characterListState = viewModel.characterList.collectAsStateWithLifecycle()

            CharacterList(
                characterListState = characterListState.value
            )
        }
    }
}