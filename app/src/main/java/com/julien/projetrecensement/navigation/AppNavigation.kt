package com.julien.projetrecensement.navigation

import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.julien.projetrecensement.presentation.LoginScreen
import com.julien.projetrecensement.presentation.PapillonDetailsScreen
import com.julien.projetrecensement.presentation.PapillonScreen
import kotlinx.serialization.Serializable


@Serializable
object LoginRoute

@Serializable
object PapillonsListRoute {}

@Serializable
data class PapillonDetailRoute(val id: Int) {}


@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        // L'appli démarre sur l'écran de connexion
        // (qui se connecte tout seul si des identifiants sont sauvegardés)
        startDestination = LoginRoute,
        // safeDrawingPadding : évite que le contenu passe sous la barre d'état
        // (heure, batterie) et la barre de navigation, à cause de enableEdgeToEdge()
        modifier = modifier.safeDrawingPadding(),
    ) {
        composable<LoginRoute> {
            LoginScreen(
                onLoggedIn = {
                    // popUpTo + inclusive : on retire l'écran de connexion de la pile,
                    // ainsi le bouton retour ne ramène pas au login
                    navController.navigate(PapillonsListRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                }
            )
        }
        composable<PapillonsListRoute> {
            PapillonScreen(
                onPapillonClick = { id -> navController.navigate(PapillonDetailRoute(id)) },
                onLoggedOut = {
                    navController.navigate(LoginRoute) {
                        popUpTo(PapillonsListRoute) { inclusive = true }
                    }
                }
            )
        }
        // creation des routes pour la navigation
        composable<PapillonDetailRoute> { entry ->
            val route = entry.toRoute<PapillonDetailRoute>()
            PapillonDetailsScreen(papillonId = route.id)
        }
    }
}
