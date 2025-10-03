package com.vinu.characterlist.presenter

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.vinu.characterlist.R
import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.presenter.components.DetailsInfoSection
import com.vinu.characterlist.presenter.components.DetailsTopView
import com.vinu.characterlist.utils.AppDimens
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailScreen(
    character: Characters,
    onDismissed: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState()
    val coroutineScope = rememberCoroutineScope()

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = {
            onDismissed()
            coroutineScope.launch {
                sheetState.hide()
            }
        }
    ) {

        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(AppDimens.mediumPadding)
        ) {

            DetailsTopView(character = character)

            Text(
                text = stringResource(id = R.string.more_info),
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = AppDimens.largeFontSize,
                modifier = Modifier.padding(vertical = AppDimens.mediumPadding)
            )

            DetailsInfoSection(character = character)
        }
    }
}