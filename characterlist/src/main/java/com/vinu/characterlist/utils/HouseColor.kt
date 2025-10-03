package com.vinu.characterlist.utils

import androidx.compose.ui.graphics.Color

enum class HouseColor(val color: Color) {
    Gryffindor(Color(0xFF740001)),
    Slytherin(Color(0xFF1a472a)),
    Ravenclaw(Color(0xFF0c1a40)),
    Hufflepuff(Color(0xFFeeb939));

    companion object {
        fun fromName(house: String): Color {
            return try {
                valueOf(house).color
            } catch (_: IllegalArgumentException) {
                Color.LightGray
            }
        }
    }
}