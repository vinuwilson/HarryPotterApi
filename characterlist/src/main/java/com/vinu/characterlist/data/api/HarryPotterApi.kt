package com.vinu.characterlist.data.api

import com.vinu.characterlist.data.dto.CharactersDto

interface HarryPotterApi {

    suspend fun getCharacterList(): List<CharactersDto>

}
