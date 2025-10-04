package com.vinu.harrypotterapi.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import com.vinu.harrypotterapi.R

data class BottomNavigationItems<T : Any>(
    val title: Int,
    val route: T,
    val selectedIcon: ImageVector,
    val unSelectedIcon: ImageVector
)

val bottomBarList = listOf(
    BottomNavigationItems(
        title = R.string.bottom_title_characters,
        route = CharacterList,
        selectedIcon = Icons.Filled.Groups,
        unSelectedIcon = Icons.Outlined.Groups
    )
)

@Composable
fun BottomBarNav(
    navController: NavHostController
) {

    var selectedDestination by rememberSaveable { mutableIntStateOf(0) }

    NavigationBar {
        bottomBarList.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedDestination == index,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                    selectedDestination = index
                },
                icon = {
                    Icon(
                        imageVector = if (index == selectedDestination) {
                            item.selectedIcon
                        } else {
                            item.unSelectedIcon
                        },
                        contentDescription = stringResource(item.title)
                    )
                },
                alwaysShowLabel = false,
                label = { Text(stringResource(item.title)) }
            )
        }
    }
}