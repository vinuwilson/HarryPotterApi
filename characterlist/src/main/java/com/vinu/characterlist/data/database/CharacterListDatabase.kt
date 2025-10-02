package com.vinu.characterlist.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.vinu.characterlist.data.dto.CharactersDto

@Database(entities = [CharactersDto::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class CharacterListDatabase : RoomDatabase() {
    abstract fun characterDao(): CharacterDao
}