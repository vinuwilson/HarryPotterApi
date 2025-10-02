package com.vinu.characterlist.presenter

import com.vinu.characterlist.domain.model.Characters

data class CharacterListState(
    val isLoading: Boolean = false,
    val characterList: List<Characters>? = emptyList()
)
