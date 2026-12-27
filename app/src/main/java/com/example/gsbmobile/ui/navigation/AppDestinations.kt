package com.example.gsbmobile.ui.navigation

import com.example.gsbmobile.R

/**
 * Onglets de la barre de navigation.
 *
 * @property route nom de la route
 * @property label libellé affiché
 * @property icon ressource de l’icône
 */
enum class AppDestinations(
    var route: String,
    val label: String,
    val icon: Int,
) {
    SCHEDULE("schedule", "Rendez-vous", R.drawable.ic_schedule),
    HOME("home", "Tableau de bord", R.drawable.ic_home),
    PROFILE("profile", "Profil", R.drawable.ic_profile),
}