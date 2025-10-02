package com.vinu.characterlist.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.vinu.characterlist.data.dto.CharactersDto
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacterList(characterList: List<CharactersDto>)

    @Query("SELECT * from character_tbl")
    fun getCharacterList(): Flow<List<CharactersDto>>

}