package com.julien.projetbutterfly.navigation

import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.julien.projetbutterfly.presentation.EditionObservationScreen
import com.julien.projetbutterfly.presentation.LieuScreen
import com.julien.projetbutterfly.presentation.LoginScreen
import com.julien.projetbutterfly.presentation.MapScreen
import com.julien.projetbutterfly.presentation.MonObservationScreen
import com.julien.projetbutterfly.presentation.ObservationsScreen
import com.julien.projetbutterfly.presentation.PapillonDetailsScreen
import com.julien.projetbutterfly.presentation.PapillonScreen
import kotlinx.serialization.Serializable


@Serializable
object LoginRoute

@Serializable
object PapillonsListRoute {}

@Serializable
data class PapillonDetailRoute(val id: Int) {}

@Serializable
object MapRoute

@Serializable
object LieuRoute
@Serializable
data class ObservationsRoute(val type: String, val nom: String)
@Serializable
data class EditionObservationRoute(val releve: String) {
}

@Serializable
object MonObservationRoute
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
                },
                onMapClick = {
                    navController.navigate(MapRoute)
                },
                onLieuClick = {
                    navController.navigate(LieuRoute)
                },
                onMonObservationClick = {
                    navController.navigate(MonObservationRoute)
                }
            )
        }

        // creation Papillon detail navigation
        composable<PapillonDetailRoute> { entry ->
            val route = entry.toRoute<PapillonDetailRoute>()
            PapillonDetailsScreen(papillonId = route.id)
        }

        // creation map navigation
        composable<MapRoute> {
            MapScreen()
        }
        // creation lieu navigation
        composable<LieuRoute> {
            LieuScreen(
                onPaysClick = { pays -> navController.navigate(ObservationsRoute("pays", pays)) },
                onVilleClick = { ville -> navController.navigate(ObservationsRoute("ville", ville)) }
            )
        }
        // creation Observation navigation
        composable<ObservationsRoute> { entry ->
            val route = entry.toRoute<ObservationsRoute>()
            ObservationsScreen(type = route.type, nom = route.nom)
        }

        // creation Mon Observation navigation
        composable<MonObservationRoute> {
            MonObservationScreen(
                onEditer = { releve -> navController.navigate(EditionObservationRoute(releve)) }
            )
        }

        // creation Edition navigation
        composable<EditionObservationRoute> { entry ->
            val route = entry.toRoute<EditionObservationRoute>()
            EditionObservationScreen(
                releve = route.releve,
                onTermine = { navController.popBackStack() }
            )
        }
    }
}
