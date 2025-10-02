package com.vinu.characterlist.domain.usecase

import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.domain.repository.CharacterListRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetCharacterList @Inject constructor(
    private val repository: CharacterListRepository
) {
    fun getCharacterList(): Flow<Result<List<Characters>>> {
        return flow {
            emit(repository.getCharacterList())
        }.catch {
            emit(Result.failure(RuntimeException("Something went wrong")))
        }
    }
}
