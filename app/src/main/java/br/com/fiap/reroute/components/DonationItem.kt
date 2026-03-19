package br.com.fiap.reroute.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.fiap.reroute.model.Donation
import br.com.fiap.reroute.model.SizeType
import br.com.fiap.reroute.model.StatusType
import br.com.fiap.reroute.ui.theme.verdeEscuro

@Composable
fun DonationItem(item: Donation) {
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
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(0.55f)
                ) {
                    Text(
                        text = item.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = Color(0xFF1E1E1E),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SizeChip(sizeLabel)

                    Spacer(modifier = Modifier.width(8.dp))

                    StatusChip(
                        text = statusConfig.text,
                        bgColor = statusConfig.bgColor,
                        textColor = statusConfig.textColor,
                        icon = statusConfig.icon
                    )
                }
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
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(0.68f),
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
private fun SizeChip(text: String) {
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
private fun StatusChip(
    text: String,
    bgColor: Color,
    textColor: Color,
    icon: ImageVector
) {
    Surface(
        shape = RoundedCornerShape(50.dp),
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

private data class DonationStatusUi(
    val text: String,
    val bgColor: Color,
    val textColor: Color,
    val icon: ImageVector
)