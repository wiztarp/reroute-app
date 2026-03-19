package br.com.fiap.reroute.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Recycling
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import br.com.fiap.reroute.navigation.Destination
import br.com.fiap.reroute.ui.theme.RecipesTheme
import br.com.fiap.reroute.ui.theme.azulClaro
import br.com.fiap.reroute.ui.theme.preto
import br.com.fiap.reroute.ui.theme.verde
import br.com.fiap.reroute.ui.theme.verdeClaroCard
import br.com.fiap.reroute.ui.theme.verdeEscuro
import br.com.fiap.reroute.ui.theme.lilasClaro

@Composable
fun HomeReRouteScreen(navController: NavController) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F6))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            // HEADER SUPERIOR
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                verdeEscuro,
                                Color(0xFF4FA57A)
                            )
                        ),
                        shape = RoundedCornerShape(
                            bottomStart = 30.dp,
                            bottomEnd = 30.dp
                        )
                    )
                    .padding(horizontal = 22.dp, vertical = 18.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color.White.copy(alpha = 0.22f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Recycling,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "ReRoute",
                        fontSize = 29.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Conectando quem doa, quem recebe\ne quem entrega.",
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = Color.White.copy(alpha = 0.95f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Column(
                modifier = Modifier.padding(horizontal = 14.dp)
            ) {
                Text(
                    text = "COMO DESEJA PARTICIPAR?",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF8D9792),
                    letterSpacing = 0.5.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                ParticipacaoButton(
                    titulo = "Doador",
                    descricao = "Compartilhe itens que não\nusa mais",
                    corFundo = verdeClaroCard,
                    icone = {
                        Icon(
                            imageVector = Icons.Default.FavoriteBorder,
                            contentDescription = null,
                            tint = preto
                        )
                    },
                    onClick = {
                        navController.navigate(Destination.NovaDoacaoScreen.route)
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                ParticipacaoButton(
                    titulo = "Receptor",
                    descricao = "Encontre itens disponíveis\npara você",
                    corFundo = azulClaro,
                    icone = {
                        Icon(
                            imageVector = Icons.Default.Handshake,
                            contentDescription = null,
                            tint = Color(0xFF2E86C1)
                        )
                    },
                    onClick = {
                        navController.navigate(Destination.DoacoesScreen.route)
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                ParticipacaoButton(
                    titulo = "Transportador",
                    descricao = "Ajude a entregar itens\nsolicitados",
                    corFundo = lilasClaro,
                    icone = {
                        Icon(
                            imageVector = Icons.Default.DirectionsBike,
                            contentDescription = null,
                            tint = Color(0xFF9B59B6)
                        )
                    },
                    onClick = {
                        navController.navigate(Destination.GestaoTransporteScreen.route)
                    }
                )

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedButton(
                    onClick = {
                        navController.navigate(Destination.ImpactoScreen.route)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = verde
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Recycling,
                        contentDescription = null,
                        tint = verde
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Ver Impacto ESG",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = verde
                    )
                }
            }
        }
    }
}

@Composable
fun ParticipacaoButton(
    titulo: String,
    descricao: String,
    corFundo: Color,
    icone: @Composable () -> Unit,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = corFundo),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(112.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 14.dp)
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color.White.copy(alpha = 0.30f)
            ) {
                Box(
                    modifier = Modifier.padding(14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    icone()
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = titulo,
                    color = preto,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = descricao,
                    color = preto.copy(alpha = 0.75f),
                    fontSize = 14.sp,
                    lineHeight = 18.sp
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = preto.copy(alpha = 0.55f)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HomeReRoutePreview() {
    RecipesTheme {
        HomeReRouteScreen(rememberNavController())
    }
}