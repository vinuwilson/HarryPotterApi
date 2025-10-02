package com.vinu.characterlist

import com.vinu.characterlist.data.api.HarryPotterApi
import com.vinu.characterlist.data.dto.CharactersDto
import com.vinu.characterlist.data.repository.CharacterListService
import com.vinu.characterlist.utils.BaseUnitTest
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class CharacterListServiceShould: BaseUnitTest() {

    private lateinit var service: CharacterListService
    private val api: HarryPotterApi = mock()
    private val charactersDto: List<CharactersDto> = mock()
    private val expected = Result.success(charactersDto)
    private val exception = RuntimeException("Something went wrong")

    @Test
    fun `invoke character list api at least once`() = runTest {

        mockSuccessfulCase()

        service.getCharacterList()

        verify(api, times(1)).getCharacterList()
    }

    @Test
    fun `emit character list received from api`() = runTest {

        mockSuccessfulCase()

        assertEquals(expected, service.getCharacterList())
    }

    @Test
    fun `emit error when error received from api`() = runTest {

        mockFailureCase()

        assertEquals(exception.message, service.getCharacterList().exceptionOrNull()!!.message)
    }

    private suspend fun mockSuccessfulCase() {

        whenever(api.getCharacterList()).thenReturn(charactersDto)

        service = CharacterListService(api)
    }

    private suspend fun mockFailureCase() {

        whenever(api.getCharacterList()).thenThrow(
            RuntimeException("Back end exception")
        )

        service = CharacterListService(api)
    }
}