package com.vinu.characterlist.presenter.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.presenter.CharacterDetailScreen
import com.vinu.characterlist.utils.AppDimens
import com.vinu.characterlist.utils.CoilImage
import com.vinu.characterlist.utils.HouseColor
import com.vinu.characterlist.utils.getCharacterItem

@Composable
fun SingleCharacter(
    character: Characters
) {
    var showDetailScreen by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppDimens.mediumPadding)
            .clickable {
                showDetailScreen = !showDetailScreen
            },
        elevation = CardDefaults
            .elevatedCardElevation(AppDimens.cardElevation),
        colors = CardDefaults
            .cardColors(containerColor = MaterialTheme.colorScheme.onPrimary)
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CoilImage(
                imageUri = character.image,
                modifier = Modifier
                    .padding(AppDimens.smallPadding)
                    .clip(CircleShape)
                    .size(AppDimens.listImageSize)
                    .border(
                        width = AppDimens.imageBorder,
                        color = HouseColor.fromName(character.house),
                        shape = CircleShape
                    ),
                contentScale = ContentScale.FillBounds,
                contentDescription = character.name
            )

            Column(
                modifier = Modifier
                    .padding(AppDimens.largePadding)
                    .fillMaxSize()
            ) {
                Text(
                    text = character.name,
                    fontSize = AppDimens.largeFontSize,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = character.species,
                    fontSize = AppDimens.mediumFontSize,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = character.actor,
                    fontStyle = FontStyle.Italic,
                    fontSize = AppDimens.smallFontSize,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }

    if (showDetailScreen) {
        CharacterDetailScreen(
            character = character
        ) {
            showDetailScreen = !showDetailScreen
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SingleCharacterPreview() {
    SingleCharacter(
        character = getCharacterItem()
    )
}