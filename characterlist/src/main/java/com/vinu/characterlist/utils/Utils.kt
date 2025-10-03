package com.vinu.characterlist.utils

import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.domain.model.Wand
import java.text.SimpleDateFormat
import java.util.Locale

fun getCharacterItem() = Characters(
    actor = "Daniel Radcliffe",
    alive = true,
    alternateActors = emptyList(),
    alternateNames = emptyList(),
    ancestry = "half-blood",
    dateOfBirth = "31-07-1980",
    eyeColour = "white",
    gender = "male",
    hairColour = "black",
    hogwartsStaff = false,
    hogwartsStudent = true,
    house = "Gryffindor",
    id = "1",
    image = "https://ik.imagekit.io/hpapi/harry.jpg",
    name = "Harry Potter",
    patronus = "stag",
    species = "human",
    wand = Wand("phoenix tail feather", 11.0, "holly"),
    wizard = true,
    yearOfBirth = 1980
)


fun formatDate(dateString: String): String {
    val inputSdf = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
    val outputSdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    return try {
        val date = inputSdf.parse(dateString)
        if (date != null) outputSdf.format(date) else dateString
    } catch (_: Exception) {
        dateString
    }
}