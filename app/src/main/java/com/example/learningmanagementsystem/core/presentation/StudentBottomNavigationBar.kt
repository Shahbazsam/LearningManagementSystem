package com.example.learningmanagementsystem.core.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.learningmanagementsystem.ui.theme.BackGround


@Composable
fun StudentBottomNavigationBar(
    navController: NavController
) {
    val navBackStack by navController.currentBackStackEntryAsState()
    val currentDestination : NavDestination? = navBackStack?.destination

    val showBottomNav = StudentBottomDestinations.entries
        .map { it.route::class }
        .any { route ->
            currentDestination?.hierarchy?.any {
                it.hasRoute(route)
            } == true
        }
    AnimatedVisibility(visible = showBottomNav) {
        BottomAppBar(
            containerColor = BackGround
        ) {
            StudentBottomDestinations.entries.map { bottomNavigationItem ->
                val isSelected = currentDestination?.hierarchy?.any {
                    it.hasRoute(bottomNavigationItem.route::class)
                } == true

                if (currentDestination != null){
                    NavigationBarItem(
                        colors = NavigationBarItemDefaults.colors(

                        ),
                        selected = isSelected,
                        onClick = {
                            navController.navigate(bottomNavigationItem.route){
                                popUpTo(Destinations.StudentMainScreenRoute){
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) bottomNavigationItem.selectedIcon else bottomNavigationItem.unSelectedIcon,
                                contentDescription = bottomNavigationItem.label
                            )
                        },
                        alwaysShowLabel = isSelected,
                        label = {
                            Text(
                                bottomNavigationItem.label
                            )
                        }
                    )
                }
            }
        }
    }
}