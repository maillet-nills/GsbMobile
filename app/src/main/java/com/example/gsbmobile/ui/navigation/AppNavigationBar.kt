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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.savedstate.read
import com.example.gsbmobile.data.AppDatabase
import com.example.gsbmobile.data.models.Appointment
import com.example.gsbmobile.data.models.Professional
import com.example.gsbmobile.data.models.User
import com.example.gsbmobile.ui.screens.AddProfessionalScreen
import com.example.gsbmobile.ui.screens.ChooseDateTimeScreen
import com.example.gsbmobile.ui.screens.ChooseProfessionalScreen
import com.example.gsbmobile.ui.screens.HomeScreen
import com.example.gsbmobile.ui.screens.ProfileScreen
import com.example.gsbmobile.ui.screens.ScheduleScreen
import com.example.gsbmobile.ui.theme.Info
import kotlinx.coroutines.launch
import java.time.LocalTime
import java.time.format.DateTimeFormatter


/**
 * Barre de navigation et routes de la partie connectée.
 *
 * @param currentUser utilisateur connecté
 * @param modifier mise en page
 */
@Composable
fun AppNavigationBar(
    currentUser: User?,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val professionalDao = AppDatabase.getInstance(context).professionalDao()
    val appointmentDao = AppDatabase.getInstance(context).appointmentDao()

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
            composable(AppDestinations.SCHEDULE.route) {
                var appointments by remember { mutableStateOf(emptyList<Appointment>()) }

                LaunchedEffect(Unit) {
                    appointments = appointmentDao.getAllAppointments()
                }

                ScheduleScreen(
                    appointments = appointments,
                    onDeleteClick = {
                        id ->
                        scope.launch {
                            appointments.find { it.id == id }?.let { appointmentDao.deleteAppointment(it) }
                            appointments = appointmentDao.getAllAppointments()
                        }
                    }
                )
            }
            composable(AppDestinations.HOME.route) {
                HomeScreen(
                    onNewAppointmentClick = { navController.navigate("chooseProfessional") },
                    onNewProfessionalClick = { navController.navigate("addProfessional") }
                )
            }
            composable("chooseProfessional") {
                var professionals by remember { mutableStateOf(emptyList<Professional>()) }

                LaunchedEffect(Unit) {
                    professionals = professionalDao.getAllProfessionals()
                }

                ChooseProfessionalScreen(
                    professionals = professionals,
                    onBackClick = { navController.popBackStack() },
                    onFilterChange = { city, postalCode ->
                        scope.launch {
                            professionals = if (city.isEmpty() && postalCode.isEmpty()) {
                                professionalDao.getAllProfessionals()
                            } else {
                                professionalDao.findByCityOrPostalCode(city, postalCode)
                            }
                        }
                    },
                    onDeleteClick = { id ->
                        scope.launch {
                            professionals.find { it.id == id }?.let { professionalDao.deleteProfessional(it) }
                            professionals = professionals.filter { it.id != id }
                        }
                    },
                    onConfirmClick = { id -> navController.navigate("chooseDateTime/$id") }
                )
            }
            composable("chooseDateTime/{professionalId}") { entry ->
                val professionalId = entry.arguments?.read { getString("professionalId") }?.toInt()

                ChooseDateTimeScreen(
                    onBackClick = { navController.popBackStack() },
                    onConfirmClick = { date, time ->
                        if (currentUser != null && professionalId != null) {
                            scope.launch {
                                val hour = LocalTime.parse(time, DateTimeFormatter.ofPattern("H:mm"))
                                appointmentDao.insertAppointment(
                                    Appointment(
                                        id = 0,
                                        date = date.atTime(hour),
                                        userId = currentUser.id,
                                        professionalId = professionalId
                                    )
                                )
                                navController.popBackStack(AppDestinations.HOME.route, false)
                            }
                        }
                    }
                )
            }
            composable("addProfessional") {
                AddProfessionalScreen(
                    onBackClick = { navController.popBackStack() },
                    onSaveClick = { navController.navigate(AppDestinations.HOME.route) }
                )
            }
            composable(AppDestinations.PROFILE.route) { ProfileScreen(currentUser = currentUser) }
        }
    }
}