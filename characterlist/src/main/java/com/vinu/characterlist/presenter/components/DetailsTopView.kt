package com.vinu.characterlist.presenter.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.utils.AppDimens
import com.vinu.characterlist.utils.CoilImage
import com.vinu.characterlist.utils.HouseColor
import com.vinu.characterlist.utils.formatDate
import com.vinu.characterlist.utils.getCharacterItem


@Composable
fun DetailsTopView(
    character: Characters
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(AppDimens.cornerRadius)
            ),
        contentAlignment = Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppDimens.mediumPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {
            CoilImage(
                imageUri = character.image,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(AppDimens.imageSize)
                    .border(
                        width = AppDimens.imageBorder,
                        color = HouseColor.fromName(character.house),
                        shape = CircleShape
                    )
            )

            Text(
                text = character.name,
                fontWeight = FontWeight.Bold,
                fontSize = AppDimens.extraLargeFontSize,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = character.species,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = AppDimens.smallFontSize,
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppDimens.mediumPadding),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Left,
                    text = character.actor,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = AppDimens.smallFontSize,
                )

                Text(
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Right,
                    text = if (character.dateOfBirth.isNotEmpty()) formatDate(character.dateOfBirth) else "",
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = AppDimens.smallFontSize,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CharacterDetailScreenPreview() {
    DetailsTopView(
        character = getCharacterItem(),
    )
}