package br.com.fiap.reroute.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.LocationOn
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.fiap.reroute.model.Donation
import br.com.fiap.reroute.ui.theme.RecipesTheme
import br.com.fiap.reroute.ui.theme.roxo
import br.com.fiap.reroute.ui.theme.verde

@Composable
fun TransporteItem(donation: Donation = Donation()){

    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier
                .padding(16.dp)
                .clickable(onClick = { }),
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(donation.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
//                    Text(donation.size, color = Color.Gray, fontSize = 13.sp)
                }

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color.Cyan
                ) {
//                    Text(
//                        text = donation.status,
//                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
//                        color = botaoCor,
//                        fontSize = 12.sp
//                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(donation.description, fontSize = 14.sp)

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = "Localização",
                    tint = Color.Gray,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(donation.address, fontSize = 12.sp, color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(12.dp))

            val entregue = donation.status.toString().contains("ENTREGUE")

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (entregue) Color(0xFF4CAF50) else roxo
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = if (entregue) Icons.Default.CheckCircle else Icons.Default.DirectionsBike,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))
            }
        }
    }
}

@Preview
@Composable
private fun TransportItemPreview() {
    RecipesTheme() {
        TransporteItem()
    }
    
}
