package com.vinu.characterlist

import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.domain.repository.CharacterListRepository
import com.vinu.characterlist.domain.usecase.GetCharacterList
import com.vinu.characterlist.utils.BaseUnitTest
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class GetCharacterListShould : BaseUnitTest() {

    private lateinit var getCharacterList: GetCharacterList
    private val repository: CharacterListRepository = mock()
    private val characters: List<Characters> = mock()
    private val expected = Result.success(characters)
    private val exception = RuntimeException("Something went wrong")

    @Test
    fun `invoke character list repository at least once`() = runTest {

        mockSuccessfulCase()

        getCharacterList.getCharacterList().first()

        verify(repository, times(1)).getCharacterList()
    }

    @Test
    fun `emit character list received from repository`() = runTest {

        mockSuccessfulCase()

        assertEquals(expected, getCharacterList.getCharacterList().first())
    }

    @Test
    fun `emit error when error received from repository`() = runTest {

        mockFailureCase()

        assertEquals(exception.message, getCharacterList.getCharacterList().first().exceptionOrNull()!!.message)
    }

    private suspend fun mockSuccessfulCase() {

        whenever(repository.getCharacterList()).thenReturn(
            Result.success(characters)
        )

        getCharacterList = GetCharacterList(repository)
    }

    private suspend fun mockFailureCase() {

        whenever(repository.getCharacterList()).thenReturn(
            Result.failure(RuntimeException("Something went wrong"))
        )

        getCharacterList = GetCharacterList(repository)
    }
}