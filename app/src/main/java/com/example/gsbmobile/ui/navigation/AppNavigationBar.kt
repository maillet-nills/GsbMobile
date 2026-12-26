package com.example.gsbmobile.ui.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.gsbmobile.data.models.User
import com.example.gsbmobile.ui.screens.AddProfessionalScreen
import com.example.gsbmobile.ui.screens.HomeScreen
import com.example.gsbmobile.ui.screens.ProfileScreen
import com.example.gsbmobile.ui.screens.ScheduleScreen
import com.example.gsbmobile.ui.theme.Info


@Composable
fun AppNavigationBar(
    currentUser: User?,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.primary) {
                AppDestinations.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(AppDestinations.HOME.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                painter = painterResource(destination.icon),
                                contentDescription = destination.label,
                                modifier = Modifier.size(32.dp)
                            )
                        },
                        label = { Text(destination.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Info,
                            selectedTextColor = Info,
                            unselectedIconColor = MaterialTheme.colorScheme.secondary,
                            unselectedTextColor = MaterialTheme.colorScheme.secondary,
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppDestinations.HOME.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = {
                fadeIn(tween(210, delayMillis = 90)) +
                        scaleIn(initialScale = 0.92f, animationSpec = tween(210, delayMillis = 90))
            },
            exitTransition = {
                fadeOut(tween(90))
            }
        ) {
            composable(AppDestinations.SCHEDULE.route) { ScheduleScreen() }
            composable(AppDestinations.HOME.route) {
                HomeScreen(
                    onNewProfessionalClick = { navController.navigate("addProfessional")}
                )
            }
            composable("addProfessional") {
                AddProfessionalScreen(
                    onBackClick = { navController.popBackStack() },
                    onSaveClick = { navController.navigate(AppDestinations.HOME.route) }
                )
            }
            composable(AppDestinations.PROFILE.route) { ProfileScreen() }
        }
    }
}