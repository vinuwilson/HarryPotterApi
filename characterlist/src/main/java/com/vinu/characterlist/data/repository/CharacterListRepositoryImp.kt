package com.vinu.characterlist.data.repository

import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.domain.repository.CharacterListRepository
import java.lang.Exception
import javax.inject.Inject

class CharacterListRepositoryImp @Inject constructor(
    private val service: CharacterListService,
    private val mapper: CharacterMapper
) : CharacterListRepository {

    override suspend fun getCharacterList(): Result<List<Characters>> {
        return try {
            val characters = service.getCharacterList()
            if (characters.isSuccess) {
                Result.success(mapper.invoke(characters.getOrDefault(emptyList())))
            } else {
                Result.failure(RuntimeException("Something went wrong"))
            }
        } catch (e: Exception) {
            Result.failure(RuntimeException("Something went wrong", e))
        }
    }
}