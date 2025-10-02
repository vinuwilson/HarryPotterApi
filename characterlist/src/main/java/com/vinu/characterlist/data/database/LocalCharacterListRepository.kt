package com.vinu.characterlist.data.database

import com.vinu.characterlist.data.dto.CharactersDto
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocalCharacterListRepository @Inject constructor(
    private val characterDao: CharacterDao
) {

    fun getLocalCharacterList(): Flow<List<CharactersDto>> = characterDao.getCharacterList()

    suspend fun insertCharacterList(characterList: List<CharactersDto>) =
        characterDao.insertCharacterList(characterList)
}