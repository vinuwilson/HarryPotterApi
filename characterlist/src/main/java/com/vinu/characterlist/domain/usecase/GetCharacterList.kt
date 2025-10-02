package com.vinu.characterlist.domain.usecase

import com.vinu.characterlist.domain.model.Characters
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetCharacterList @Inject constructor(

) {
    fun getCharacterList(): Flow<Result<List<Characters>>> {
        return flow {

        }
    }

}
