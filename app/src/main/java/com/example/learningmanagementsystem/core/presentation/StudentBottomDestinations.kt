package com.example.learningmanagementsystem.core.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Home
import androidx.compose.ui.graphics.vector.ImageVector

enum class StudentBottomDestinations(
    val label  : String,
    val selectedIcon : ImageVector,
    val unSelectedIcon: ImageVector,
    val route: Destinations
) {
    StudentMainScreen(
        label = "Home",
        selectedIcon = Icons.Filled.Home,
        unSelectedIcon = Icons.Outlined.Home,
        route = Destinations.StudentMainScreenRoute
    ),
    Chat(
        label = "Chat",
        selectedIcon = Icons.Filled.ChatBubbleOutline,
        unSelectedIcon = Icons.Outlined.ChatBubbleOutline,
        route = Destinations.ChatGraph
    )
}