package com.vinu.characterlist.data.repository

import com.vinu.characterlist.data.dto.CharactersDto
import com.vinu.characterlist.data.dto.toCharacters
import com.vinu.characterlist.domain.model.Characters
import javax.inject.Inject

class CharacterMapper @Inject constructor() :Function1<List<CharactersDto>, List<Characters>> {
    override fun invoke(characters: List<CharactersDto>): List<Characters> {
        return characters.map {
            it.toCharacters()
        }
    }
}