package br.com.fiap.reroute.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Recycling
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.CardDefaults.cardElevation
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import br.com.fiap.reroute.navigation.Destination
import br.com.fiap.reroute.repository.getQuantidadeDisponivel
import br.com.fiap.reroute.repository.getQuantidadeEntregue
import br.com.fiap.reroute.repository.getQuantidadeSolicitado
import br.com.fiap.reroute.repository.getTotalDeDoacoes
import br.com.fiap.reroute.ui.theme.RecipesTheme
import br.com.fiap.reroute.ui.theme.backgroundGray
import br.com.fiap.reroute.ui.theme.roxo
import br.com.fiap.reroute.ui.theme.verde
import br.com.fiap.reroute.ui.theme.verdeClaroCard
import br.com.fiap.reroute.ui.theme.verdeEscuro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImpactoESGScreen(navController: NavController) {

    val totalDoacoes = getTotalDeDoacoes().toInt()
    val disponiveis = getQuantidadeDisponivel().toInt()
    val emAndamento = getQuantidadeSolicitado().toInt()
    val entregues = getQuantidadeEntregue().toInt()

    val taxaConclusao =
        if (totalDoacoes > 0) entregues.toFloat() / totalDoacoes.toFloat() else 0f

    Scaffold(
        containerColor = backgroundGray,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Impacto ESG",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    Surface(
                        onClick = {
                            navController.navigate(Destination.HomeReRouteScreen.route)
                        },
                        shape = RoundedCornerShape(14.dp),
                        color = Color.White.copy(alpha = 0.18f),
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(verdeEscuro, Color(0xFF3E8765))
                    )
                )
                .padding(padding)
        ) {

            Column(
                modifier = Modifier
                    .padding(horizontal = 18.dp)
                    .padding(top = 10.dp, bottom = 22.dp)
            ) {

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Eco,
                        contentDescription = null,
                        tint = verdeClaroCard,
                        modifier = Modifier.size(16.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = "IMPACTO ACUMULADO",
                        color = verdeClaroCard,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "$entregues",
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "itens entregues com sucesso",
                    color = Color.White.copy(alpha = 0.95f),
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Taxa de conclusão",
                        color = Color.White.copy(alpha = 0.95f),
                        fontSize = 14.sp
                    )

                    Text(
                        text = "${(taxaConclusao * 100).toInt()}%",
                        color = verdeClaroCard,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress = { taxaConclusao },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    color = verdeClaroCard,
                    trackColor = Color.White.copy(alpha = 0.25f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                    .background(backgroundGray)
                    .padding(16.dp)
            ) {

                Text(
                    text = "Métricas de Impacto",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ImpactMetricCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.Recycling,
                        value = "${entregues * 5} kg",
                        title = "Resíduos evitados",
                        subtitle = "~5 kg por item"
                    )

                    ImpactMetricCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.Cloud,
                        value = "${String.format("%.1f", entregues * 2.3)} kg",
                        title = "CO₂ economizado",
                        subtitle = "~2.3 kg por item"
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Visão Geral",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                OverviewCard(
                    totalDoacoes,
                    disponiveis,
                    emAndamento,
                    entregues
                )

                Spacer(modifier = Modifier.height(28.dp))

                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 22.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircleOutline,
                            contentDescription = null,
                            tint = verdeEscuro,
                            modifier = Modifier.size(96.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ImpactMetricCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    value: String,
    title: String,
    subtitle: String
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        elevation = cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = verdeClaroCard)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.White.copy(alpha = 0.35f))
                    .padding(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = verdeEscuro
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = verdeEscuro
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = title,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun OverviewCard(
    total: Int,
    disponiveis: Int,
    andamento: Int,
    entregues: Int
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            OverviewRow("Total de doações", total, verdeEscuro)
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            OverviewRow("Disponíveis", disponiveis, verde)
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            OverviewRow("Em andamento", andamento, roxo)
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            OverviewRow("Entregues", entregues, verdeEscuro)
        }
    }
}

@Composable
fun OverviewRow(
    label: String,
    value: Int,
    color: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(RoundedCornerShape(50))
                    .background(color)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = label)
        }

        Text(
            text = value.toString(),
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ImpactoESGPreview() {
    RecipesTheme {
        ImpactoESGScreen(rememberNavController())
    }
}