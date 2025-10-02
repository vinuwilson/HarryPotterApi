package com.vinu.characterlist.data.repository

import android.util.Log
import androidx.sqlite.SQLiteException
import com.vinu.characterlist.data.database.LocalCharacterListRepository
import com.vinu.characterlist.data.dto.CharactersDto
import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.domain.repository.CharacterListRepository
import kotlinx.coroutines.flow.firstOrNull
import java.lang.Exception
import javax.inject.Inject

class CharacterListRepositoryImp @Inject constructor(
    private val service: CharacterListService,
    private val mapper: CharacterMapper,
    private val localRepository: LocalCharacterListRepository
) : CharacterListRepository {

    override suspend fun getCharacterList(): Result<List<Characters>> {
        return try {
            val remoteCharacters = service.getCharacterList()
            if (remoteCharacters.isSuccess) {
                val characters = remoteCharacters.getOrElse { emptyList() }
                cacheCharacters(characters)
                Result.success(mapper(characters))
            } else {
                val localCharacters = localRepository
                    .getLocalCharacterList()
                    .firstOrNull()
                    .orEmpty()

                if (localCharacters.isNotEmpty()) {
                    Result.success(mapper(localCharacters))
                } else {
                    Result.failure(RuntimeException("Character list is empty"))
                }
            }
        } catch (e: Exception) {
            Result.failure(RuntimeException("Something went wrong", e))
        }
    }

    private suspend fun cacheCharacters(characters: List<CharactersDto>) {
        try {
            localRepository.insertCharacterList(characters)
        } catch (e: SQLiteException) {
            Log.d("LocalCharacterRepo", "Cache insert failed: ${e.message}")
        }
    }
}