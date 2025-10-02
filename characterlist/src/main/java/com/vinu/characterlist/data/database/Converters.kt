package com.vinu.characterlist.data.database

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.vinu.characterlist.data.dto.WandDto
import javax.inject.Inject

@ProvidedTypeConverter
class Converters @Inject constructor() {

    @TypeConverter
    fun listToJsonString(value: List<String>?): String? = Gson().toJson(value)

    @TypeConverter
    fun jsonStringToList(value: String?) =
        Gson().fromJson(value, Array<String>::class.java).toList()

    @TypeConverter
    fun fromContributor(str: WandDto): String {
        return Gson().toJson(str)
    }

    @TypeConverter
    fun toContributor(str: String): WandDto {
        return Gson().fromJson(str, object : TypeToken<WandDto>() {}.type)
    }
}