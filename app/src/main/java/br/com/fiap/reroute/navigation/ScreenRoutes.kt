package br.com.fiap.reroute.navigation

sealed class Destination(val route: String){

    object DoacoesScreen: Destination("doacoes")
    object GestaoTransporteScreen: Destination("gestaotransporte")
    object HomeReRouteScreen: Destination("homereroute")
    object ImpactoScreen: Destination("impacto")
    object NovaDoacaoScreen: Destination("novadoacao")

}