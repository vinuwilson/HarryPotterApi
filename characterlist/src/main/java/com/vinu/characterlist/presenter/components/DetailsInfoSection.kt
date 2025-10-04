package com.vinu.characterlist.presenter.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.vinu.characterlist.domain.model.Characters
import com.vinu.characterlist.utils.AppDimens
import com.vinu.characterlist.utils.getCharacterItem

@Composable
fun DetailsInfoSection(
    character: Characters
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(AppDimens.cornerRadius)
            ),
        contentAlignment = Alignment.Center
    ) {
        Column {
            val lastIndex = character.toDetails().lastIndex
            character.toDetails().forEachIndexed { index, detail ->
                DetailsRow(detail)

                if (index < lastIndex) {
                    HorizontalDivider(
                        thickness = AppDimens.dividerThickness,
                        modifier = Modifier
                            .padding(horizontal = AppDimens.mediumPadding)
                    )
                }
            }
        }
    }
}

private fun Characters.toDetails(): List<Detail> = listOf(
    Detail("Alive", alive.toYesNo()),
    Detail("Species", species),
    Detail("Gender", gender),
    Detail("House", house),
    Detail("Date of birth", dateOfBirth),
    Detail("Year of birth", yearOfBirth.toString()),
    Detail("Wizard", wizard.toYesNo()),
    Detail("Ancestry", ancestry),
    Detail("Eye colour", eyeColour),
    Detail("Hair colour", hairColour),
    Detail("Wand wood", wand.wood),
    Detail("Wand core", wand.core),
    Detail("Wand length", wand.length.toString()),
    Detail("Patronus", patronus),
    Detail("Hogwarts student", hogwartsStudent.toYesNo()),
    Detail("Hogwarts staff", hogwartsStaff.toYesNo())
)

data class Detail(val title: String, val value: String?)

fun Boolean.toYesNo(): String? = if (this) "Yes" else "No"

@Composable
fun DetailsRow(detail: Detail) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppDimens.largePadding),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = detail.title,
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            textAlign = TextAlign.Start
        )
        detail.value?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                textAlign = TextAlign.End
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailsInfoSectionPreview() {
    DetailsInfoSection(
        character = getCharacterItem()
    )
}