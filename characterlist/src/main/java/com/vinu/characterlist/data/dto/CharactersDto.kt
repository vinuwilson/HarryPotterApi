package com.vinu.characterlist.data.dto

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.vinu.characterlist.domain.model.Characters

@Entity(tableName = "character_tbl")
data class CharactersDto(
    val actor: String = "",
    val alive: Boolean = false,
    val alternate_actors: List<String> = listOf(),
    val alternate_names: List<String> = listOf(),
    val ancestry: String = "",
    val dateOfBirth: String? = "",
    val eyeColour: String = "",
    val gender: String = "",
    val hairColour: String = "",
    val hogwartsStaff: Boolean = false,
    val hogwartsStudent: Boolean = false,
    val house: String = "",
    @PrimaryKey(autoGenerate = false)
    val id: String = "",
    val image: String = "",
    val name: String = "",
    val patronus: String = "",
    val species: String = "",
    val wand: WandDto = WandDto(),
    val wizard: Boolean = false,
    val yearOfBirth: Int? = 0
)

fun CharactersDto.toCharacters() = Characters(
    actor = actor,
    alive = alive,
    alternateActors = alternate_actors,
    alternateNames = alternate_names,
    ancestry = ancestry,
    dateOfBirth = dateOfBirth?:"",
    eyeColour = eyeColour,
    gender = gender,
    hairColour = hairColour,
    hogwartsStaff = hogwartsStaff,
    hogwartsStudent = hogwartsStudent,
    house = house,
    id = id,
    image = image,
    name = name,
    patronus = patronus,
    species = species,
    wand = wand.toWand(),
    wizard = wizard,
    yearOfBirth = yearOfBirth
)