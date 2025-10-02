package com.vinu.characterlist.data.api

import com.vinu.characterlist.data.dto.CharactersDto
import retrofit2.http.GET

interface HarryPotterApi {

    @GET("characters")
    suspend fun getCharacterList(): List<CharactersDto>

}
