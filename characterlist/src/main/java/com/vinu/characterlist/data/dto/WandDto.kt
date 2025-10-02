package com.vinu.characterlist.data.dto

import com.vinu.characterlist.domain.model.Wand

data class WandDto(
    val core: String = "",
    val length: Double? = 0.0,
    val wood: String = ""
)

fun WandDto.toWand() = Wand(
    core = core,
    length = length,
    wood = wood
)