package com.vinu.characterlist

import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.domain.usecase.GetCharacterList
import com.vinu.characterlist.presenter.CharacterListState
import com.vinu.characterlist.presenter.CharacterListViewModel
import com.vinu.characterlist.utils.BaseUnitTest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class CharacterListViewModelShould : BaseUnitTest() {

    private lateinit var viewModel: CharacterListViewModel
    private val getCharacterList: GetCharacterList = mock()
    private val characters: List<Characters> = mock()
    private val expected = CharacterListState(false, characters)
    private val exception = CharacterListState()

    @Test
    fun `invoke character list use case at least once`() = runTest {

        mockSuccessfulCase()

        viewModel.characterList.first()

        verify(getCharacterList, times(1)).getCharacterList()
    }

    @Test
    fun `emit character list when received from use case`() = runTest {

        mockSuccessfulCase()

        assertEquals(expected, viewModel.characterList.value)
    }

    @Test
    fun `emit error when error received from use case`() = runTest {

        mockFailureCase()

        assertEquals(exception, viewModel.characterList.first())
    }

    private fun mockSuccessfulCase() {
        whenever(getCharacterList.getCharacterList()).thenReturn(
            flow {
                emit(Result.success(characters))
            }
        )

        viewModel = CharacterListViewModel(getCharacterList)
    }

    private fun mockFailureCase() {
        whenever(getCharacterList.getCharacterList()).thenReturn(
            flow {
                emit(Result.failure(RuntimeException("Something went wrong")))
            }
        )

        viewModel = CharacterListViewModel(getCharacterList)
    }
}