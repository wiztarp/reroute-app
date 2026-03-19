package br.com.fiap.reroute.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import br.com.fiap.reroute.screens.DonationScreen
import br.com.fiap.reroute.screens.GestaoTransporteScreen
import br.com.fiap.reroute.screens.HomeReRouteScreen
import br.com.fiap.reroute.screens.ImpactoESGScreen
import br.com.fiap.reroute.screens.NewDonationScreen


@Composable
fun NavigationRoutes() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Destination.HomeReRouteScreen.route
    ){
        composable(Destination.HomeReRouteScreen.route) {
            HomeReRouteScreen(navController)
        }
        composable(Destination.DoacoesScreen.route){
            DonationScreen(navController)
        }
        composable(Destination.NovaDoacaoScreen.route){
            NewDonationScreen(navController)
        }
        composable(Destination.GestaoTransporteScreen.route){
            GestaoTransporteScreen(navController)
        }
        composable(Destination.ImpactoScreen.route){
            ImpactoESGScreen(navController)
        }
    }
}