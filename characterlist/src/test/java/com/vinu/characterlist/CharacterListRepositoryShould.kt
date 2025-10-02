package com.vinu.characterlist

import com.vinu.characterlist.data.database.LocalCharacterListRepository
import com.vinu.characterlist.data.dto.CharactersDto
import com.vinu.characterlist.data.repository.CharacterListRepositoryImp
import com.vinu.characterlist.data.repository.CharacterListService
import com.vinu.characterlist.data.repository.CharacterMapper
import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.domain.repository.CharacterListRepository
import com.vinu.characterlist.utils.BaseUnitTest
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class CharacterListRepositoryShould : BaseUnitTest() {

    private lateinit var repository: CharacterListRepository
    private val service: CharacterListService = mock()
    private val mapper: CharacterMapper = mock()
    private val localRepository: LocalCharacterListRepository = mock()
    private val charactersDto: List<CharactersDto> = mock()
    private val characters: List<Characters> = mock()
    private val expected = Result.success(characters)
    private val exception = RuntimeException("Something went wrong")

    @Test
    fun `invoke character list service at least once`() = runTest {

        mockSuccessfulCase()

        service.getCharacterList()

        verify(service, times(1)).getCharacterList()
    }

    @Test
    fun `emit character lsi received from service`() = runTest {

        mockSuccessfulCase()

        assertEquals(expected, repository.getCharacterList())
    }

    @Test
    fun `emit error when error received from service`() = runTest {

        mockFailureCase()

        assertEquals(exception.message, repository.getCharacterList().exceptionOrNull()!!.message)
    }

    private suspend fun mockSuccessfulCase() {

        whenever(service.getCharacterList()).thenReturn(
            Result.success(charactersDto)
        )

        whenever(mapper.invoke(charactersDto)).thenReturn(characters)

        repository = CharacterListRepositoryImp(service, mapper, localRepository)
    }

    private suspend fun mockFailureCase() {

        whenever(service.getCharacterList()).thenReturn(
            Result.failure(RuntimeException("Something went wrong"))
        )

        repository = CharacterListRepositoryImp(service, mapper, localRepository)
    }

}