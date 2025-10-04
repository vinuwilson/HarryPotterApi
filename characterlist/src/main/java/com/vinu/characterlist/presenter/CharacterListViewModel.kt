package com.vinu.characterlist.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.domain.usecase.GetCharacterList
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val getCharacterList: GetCharacterList
) : ViewModel() {

    private val _characterList = MutableStateFlow(CharacterListState())
    val characterList = _characterList.asStateFlow()

    init {
        getCharacterList()
    }

    private fun getCharacterList() {
        viewModelScope.launch {
            _characterList.update {
                it.copy(
                    isLoading = true
                )
            }
            _characterList.update {
                it.copy(
                    isLoading = false,
                    characterList = getCharacterList.getCharacterList().first()
                        .getOrDefault(emptyList())
                )
            }
        }
    }

    fun onSearch(searchQuery: String): List<Characters> =
        _characterList.value.characterList?.let {
            it.filter { character ->
                character.actor.contains(searchQuery, ignoreCase = true) ||
                        character.name.contains(searchQuery, ignoreCase = true)
            }
        } ?: emptyList()

}