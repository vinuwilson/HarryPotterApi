package com.vinu.characterlist.presenter.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import com.vinu.characterlist.R
import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.presenter.CharacterListView
import com.vinu.characterlist.utils.AppDimens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterSearchList(
    onSearch: (String) -> List<Characters>
) {
    var searchQuery by remember { mutableStateOf("") }
    var expanded by rememberSaveable { mutableStateOf(false) }

    SearchBar(
        inputField = {
            SearchBarDefaults.InputField(
                modifier = Modifier
                    .padding(AppDimens.mediumPadding),
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onSearch = { expanded = false },
                expanded = expanded,
                onExpandedChange = { expanded = it },
                placeholder = { Text(stringResource(R.string.search_placeholder)) },
                colors = SearchBarDefaults.inputFieldColors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer)
            )
        },
        expanded = expanded,
        onExpandedChange = { expanded = it },
        shape = RectangleShape,
        colors = SearchBarDefaults.colors(
            containerColor = MaterialTheme.colorScheme.onPrimary,
            dividerColor = Color.Transparent
        )
    )
    {
        CharacterListView(
            characterList = onSearch(searchQuery)
        )
    }
}