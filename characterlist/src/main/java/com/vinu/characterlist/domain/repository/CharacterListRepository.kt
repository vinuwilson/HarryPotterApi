package com.vinu.characterlist.domain.repository

import com.vinu.characterlist.domain.model.Characters

interface CharacterListRepository {

    suspend fun getCharacterList(): Result<List<Characters>>

}
