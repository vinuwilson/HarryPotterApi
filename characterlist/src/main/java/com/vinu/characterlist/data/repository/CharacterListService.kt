package com.vinu.characterlist.data.repository

import com.vinu.characterlist.data.api.HarryPotterApi
import com.vinu.characterlist.data.dto.CharactersDto
import javax.inject.Inject

class CharacterListService @Inject constructor(
    private val api: HarryPotterApi
) {
    suspend fun getCharacterList() : Result<List<CharactersDto>>{
        return try {
            Result.success(api.getCharacterList())
        }catch (e: Exception) {
            Result.failure(RuntimeException("Something went wrong", e))
        }
    }
}
