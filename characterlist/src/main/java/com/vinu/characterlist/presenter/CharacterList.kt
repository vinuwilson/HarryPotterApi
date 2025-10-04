package com.vinu.characterlist.presenter

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.vinu.characterlist.R
import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.presenter.components.CharacterSearchList
import com.vinu.characterlist.presenter.components.SingleCharacter
import com.vinu.characterlist.utils.ErrorView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterList(
    characterListState: CharacterListState,
    onSearch: (String) -> List<Characters>,
) {

    var searchFlag by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.title),
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(
                        onClick = {
                            searchFlag = !searchFlag
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = stringResource(R.string.search_icon)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        if (characterListState.isLoading) {
            Box(
                modifier = Modifier
                    .padding(paddingValues)
                    .background(MaterialTheme.colorScheme.onPrimary)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.onBackground)
            }
        } else {
            if (!characterListState.characterList.isNullOrEmpty()) {
                Column(
                    modifier = Modifier
                        .padding(paddingValues)
                        .consumeWindowInsets(paddingValues)
                ) {
                    AnimatedVisibility(
                        modifier = Modifier
                            .fillMaxWidth(),
                        visible = searchFlag,
                        enter = expandVertically(expandFrom = Alignment.Top) + fadeIn(),
                        exit = shrinkVertically(shrinkTowards = Alignment.Top) + fadeOut()
                    ) {
                        CharacterSearchList { searchQuery ->
                            onSearch(searchQuery)
                        }
                    }

                    CharacterListView(
                        characterList = characterListState.characterList
                    )
                }
            } else {
                ErrorView(stringResource(R.string.error_no_internet))
            }
        }
    }
}

@Composable
fun CharacterListView(
    characterList: List<Characters>
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.onPrimary)
    ) {
        items(
            items = characterList,
            key = { characterId -> characterId.id }
        ) { character ->
            SingleCharacter(
                character = character
            )
        }
    }
}