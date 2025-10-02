package com.vinu.characterlist.presenter

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CharacterList(
    characterListState: CharacterListState
) {
    Text(text = characterListState.characterList.toString())
}