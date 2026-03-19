package br.com.fiap.reroute.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import br.com.fiap.reroute.model.Donation
import br.com.fiap.reroute.model.SizeType
import br.com.fiap.reroute.model.StatusType
import br.com.fiap.reroute.navigation.Destination
import br.com.fiap.reroute.repository.getAllDonations
import br.com.fiap.reroute.ui.theme.RecipesTheme
import br.com.fiap.reroute.ui.theme.backgroundGray
import br.com.fiap.reroute.ui.theme.verdeClaroCard
import br.com.fiap.reroute.ui.theme.verdeEscuro

@Composable
fun DonationScreen(navController: NavController) {

    val items = getAllDonations()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGray)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            DonationHeader(
                navController = navController,
                totalItens = items.size
            )

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(items) { item ->
                    DonationCard(item = item)
                }
            }
        }
    }
}

@Composable
fun DonationHeader(
    navController: NavController,
    totalItens: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            onClick = {
                navController.navigate(Destination.HomeReRouteScreen.route)
            },
            shape = RoundedCornerShape(14.dp),
            color = verdeClaroCard
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Voltar",
                tint = verdeEscuro,
                modifier = Modifier.padding(10.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "Doações",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1D2B24)
            )

            Text(
                text = "$totalItens itens",
                fontSize = 14.sp,
                color = Color(0xFF99A39D)
            )
        }

        Surface(
            shape = RoundedCornerShape(14.dp),
            color = verdeClaroCard
        ) {
            Icon(
                imageVector = Icons.Default.Eco,
                contentDescription = "Eco",
                tint = Color(0xFF6EB88D),
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}

@Composable
fun DonationCard(item: Donation) {
    val sizeLabel = when (item.size) {
        SizeType.Pequeno -> "P"
        SizeType.Medio -> "M"
        SizeType.Grande -> "G"
        SizeType.ExtraGrande -> "GG"
        SizeType.Indefinido -> "-"
    }

    val statusConfig = when (item.status) {
        StatusType.DISPONIVEL -> DonationStatusUi(
            text = "Disponível",
            bgColor = Color(0xFFE3F3E7),
            textColor = Color(0xFF205D3F),
            icon = Icons.Default.Inventory2
        )

        StatusType.SOLICITADO -> DonationStatusUi(
            text = "Solicitado",
            bgColor = Color(0xFFE2EFFB),
            textColor = Color(0xFF3D7DB3),
            icon = Icons.Default.VolunteerActivism
        )

        StatusType.EM_ENTREGA -> DonationStatusUi(
            text = "Em entrega",
            bgColor = Color(0xFFF0E0F8),
            textColor = Color(0xFF9550BC),
            icon = Icons.Default.LocalShipping
        )

        StatusType.ENTREGUE -> DonationStatusUi(
            text = "Entregue",
            bgColor = Color(0xFFE3F6EA),
            textColor = Color(0xFF27AE60),
            icon = Icons.Default.CheckCircle
        )

        StatusType.INDEFINIDO -> DonationStatusUi(
            text = "Indefinido",
            bgColor = Color(0xFFECECEC),
            textColor = Color(0xFF777777),
            icon = Icons.Default.Inventory2
        )
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = Color.Black.copy(alpha = 0.07f),
                spotColor = Color.Black.copy(alpha = 0.07f)
            ),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = item.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = Color(0xFF1E1E1E),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(8.dp))

                SizeChip(sizeLabel)

                Spacer(modifier = Modifier.width(8.dp))

                StatusChip(
                    text = statusConfig.text,
                    bgColor = statusConfig.bgColor,
                    textColor = statusConfig.textColor,
                    icon = statusConfig.icon
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = item.description,
                fontSize = 14.sp,
                lineHeight = 24.sp,
                color = Color(0xFF55605B)
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Localização",
                        tint = Color(0xFFA3ADA7),
                        modifier = Modifier.size(15.dp)
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        text = item.address,
                        fontSize = 12.sp,
                        color = Color(0xFFA3ADA7),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (item.status == StatusType.DISPONIVEL) {
                    Spacer(modifier = Modifier.width(12.dp))

                    Button(
                        onClick = { },
                        modifier = Modifier.height(44.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = verdeEscuro,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 0.dp)
                    ) {
                        Text(
                            text = "Solicitar",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SizeChip(text: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFFE8EEEA)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
            color = Color(0xFF5C6B63),
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun StatusChip(
    text: String,
    bgColor: Color,
    textColor: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = bgColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(13.dp)
            )

            Spacer(modifier = Modifier.width(5.dp))

            Text(
                text = text,
                color = textColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

data class DonationStatusUi(
    val text: String,
    val bgColor: Color,
    val textColor: Color,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Preview(showBackground = true)
@Composable
private fun DonationPreview() {
    RecipesTheme {
        DonationScreen(rememberNavController())
    }
}