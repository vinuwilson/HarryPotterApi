package com.vinu.characterlist.utils

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.vinu.characterlist.R

@Composable
fun ErrorView(
    error: String
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        Toast.makeText(
            context,
            error,
            Toast.LENGTH_SHORT
        ).show()
    }
}

@Composable
fun CoilImage(
    modifier: Modifier = Modifier,
    imageUri: String?,
    placeholder: Int = R.drawable.placeholder,
    contentDescription : String = stringResource(R.string.content_description)
) {
    val context = LocalContext.current

    if (imageUri.isNullOrEmpty()) {
        Image(
            painter = painterResource(id = placeholder),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )

    } else {
        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(imageUri)
                .crossfade(true)
                .build(),
            contentDescription = contentDescription,
            error = painterResource(id = placeholder),
            contentScale = ContentScale.Crop,
            placeholder = painterResource(placeholder),
            modifier = modifier
                .fillMaxSize()
        )
    }
}