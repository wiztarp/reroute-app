package br.com.fiap.reroute.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import br.com.fiap.reroute.model.Donation
import br.com.fiap.reroute.model.SizeType
import br.com.fiap.reroute.model.StatusType
import br.com.fiap.reroute.navigation.Destination
import br.com.fiap.reroute.repository.addDonation
import br.com.fiap.reroute.repository.getAllDonations
import br.com.fiap.reroute.ui.theme.RecipesTheme
import br.com.fiap.reroute.ui.theme.backgroundGray
import br.com.fiap.reroute.ui.theme.verdeClaroCard
import br.com.fiap.reroute.ui.theme.verdeEscuro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewDonationScreen(navController: NavController) {

    var nome by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var endereco by remember { mutableStateOf("") }
    var tamanhoSelecionado by remember { mutableStateOf(SizeType.Medio) }

    val botaoHabilitado =
        nome.isNotBlank() && descricao.isNotBlank() && endereco.isNotBlank()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        containerColor = backgroundGray,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Nova Doação",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color(0xFF173B2E)
                    )
                },
                navigationIcon = {
                    Surface(
                        onClick = {
                            navController.navigate(Destination.HomeReRouteScreen.route)
                        },
                        shape = RoundedCornerShape(14.dp),
                        color = verdeClaroCard,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = Color(0xFF204D3A),
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = backgroundGray
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            SectionLabel("Nome do item")

            CustomTextField(
                value = nome,
                onValueChange = { nome = it },
                placeholder = "Ex: Sofá 3 lugares"
            )

            Spacer(modifier = Modifier.height(18.dp))

            SectionLabel("Descrição")

            OutlinedTextField(
                value = descricao,
                onValueChange = { descricao = it },
                placeholder = {
                    Text(
                        "Descreva o estado e detalhes do item...",
                        color = Color(0xFF98A59F)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                shape = RoundedCornerShape(20.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                    focusedBorderColor = Color(0xFFD9E1DC),
                    unfocusedBorderColor = Color(0xFFD9E1DC)
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            SectionLabel("Tamanho")

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TamanhoChip("Pequeno", SizeType.Pequeno, tamanhoSelecionado) {
                        tamanhoSelecionado = it
                    }
                    TamanhoChip("Médio", SizeType.Medio, tamanhoSelecionado) {
                        tamanhoSelecionado = it
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TamanhoChip("Grande", SizeType.Grande, tamanhoSelecionado) {
                        tamanhoSelecionado = it
                    }
                    TamanhoChip("Extra grande", SizeType.ExtraGrande, tamanhoSelecionado) {
                        tamanhoSelecionado = it
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            SectionLabel("Local de retirada")

            OutlinedTextField(
                value = endereco,
                onValueChange = { endereco = it },
                placeholder = {
                    Text(
                        "Endereço completo",
                        color = Color(0xFF98A59F)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = Color(0xFF98A59F)
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                    focusedBorderColor = Color(0xFFD9E1DC),
                    unfocusedBorderColor = Color(0xFFD9E1DC)
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = verdeClaroCard,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = Color(0xFF4F8A6B)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Ao publicar, sua doação ficará disponível para receptores na plataforma.",
                            color = Color(0xFF4F6A5E),
                            fontSize = 14.sp,
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    val novoId = getAllDonations().size + 1

                    val donation = Donation(
                        id = novoId,
                        title = nome,
                        description = descricao,
                        address = endereco,
                        status = StatusType.DISPONIVEL,
                        size = tamanhoSelecionado,
                        showButton = true
                    )

                    addDonation(donation)

                    scope.launch {
                        snackbarHostState.showSnackbar("Doação cadastrada com sucesso!")
                    }

                    navController.popBackStack()
                },
                enabled = botaoHabilitado,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = verdeEscuro,
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFFCFE2D6),
                    disabledContentColor = Color.White.copy(alpha = 0.85f)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    "Publicar Doação",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(
        text = text,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        color = Color(0xFF4F5D57)
    )
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                color = Color(0xFF98A59F)
            )
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            disabledContainerColor = Color.White,
            focusedBorderColor = Color(0xFFD9E1DC),
            unfocusedBorderColor = Color(0xFFD9E1DC)
        )
    )
}

@Composable
fun TamanhoChip(
    label: String,
    tamanho: SizeType,
    selecionado: SizeType,
    onSelect: (SizeType) -> Unit
) {
    val isSelected = tamanho == selecionado

    Surface(
        onClick = { onSelect(tamanho) },
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) verdeEscuro else Color.White,
        tonalElevation = if (isSelected) 2.dp else 0.dp,
        shadowElevation = 1.dp
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 11.dp),
            color = if (isSelected) Color.White else Color(0xFF4F5D57),
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NewDonationPreview() {
    RecipesTheme {
        Surface(color = backgroundGray) {
            NewDonationScreen(rememberNavController())
        }
    }
}