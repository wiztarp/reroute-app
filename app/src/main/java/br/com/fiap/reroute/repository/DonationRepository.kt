package br.com.fiap.reroute.repository

import androidx.compose.runtime.mutableStateListOf
import br.com.fiap.reroute.model.Donation
import br.com.fiap.reroute.model.SizeType
import br.com.fiap.reroute.model.StatusType

private val donations = mutableStateListOf<Donation>(
    Donation(id = 1
        , title = "Sofá 3 lugares"
        , description = "Sofá em bom estado, tecido azul, pequeno desgaste nas bordas"
        , address = "Av. Paulista, 1000 – São Paulo"
        , status = StatusType.ENTREGUE
        , size = SizeType.Grande
        , showButton = true),
    Donation(id = 2
        , title = "Geladeira Frost Free"
        , description = "Geladeira 340L funcionando perfeitamente, apenas 3 anos de uso"
        , address = "Rua das Flores, 45 – Campinas"
        , status = StatusType.SOLICITADO
        , size = SizeType.Grande
        , showButton = true),
    Donation(id = 3
        , title = "Conjunto de livros didáticos"
        , description = "20 livros do ensino médio em ótimo estado"
        , address = "Rua Augusta, 200 – São Paulo"
        , status = StatusType.SOLICITADO
        , size = SizeType.Medio
        , showButton = true),
    Donation(id = 4
        , title = "Bicicleta infantil"
        , description = "Bicicleta aro 16 com rodinhas, cor vermelha, ótimo estado"
        , address = "Av. Brasil, 500 – Santos"
        , status = StatusType.EM_ENTREGA
        , size = SizeType.Medio
        , showButton = true),
    Donation(id = 5
        , title = "Roupas infantis"
        , description = "Lote de roupas tamanho 4–6 anos, lavadas e em bom estado"
        , address = "Centro – São Paulo"
        , status = StatusType.ENTREGUE
        , size = SizeType.Pequeno
        , showButton = true),
    Donation(
        id = 6,
        title = "Mesa de jantar com 4 cadeiras",
        description = "Mesa de madeira em ótimo estado com 4 cadeiras estofadas",
        address = "Rua Vergueiro, 250 – São Paulo",
        status = StatusType.DISPONIVEL,
        size = SizeType.Grande,
        showButton = true
    )


)

fun getAllDonations(): List<Donation> = donations

fun addDonation(donation: Donation) {
    donations.add(donation)
}

fun getDonationByStatus(id: Int) = getAllDonations()
    .filter { donation ->
       donation.id ==id;
    }

fun getQuantidadeEmEntrega(): String =
    getAllDonations()
        .count { it.status == StatusType.EM_ENTREGA }
        .toString()

fun getQuantidadeSolicitado(): String =
    getAllDonations()
        .count { it.status == StatusType.SOLICITADO }
        .toString()

fun getQuantidadeEntregue(): String =
    getAllDonations()
        .count { it.status == StatusType.ENTREGUE }
        .toString()

fun getQuantidadeDisponivel(): String =
    getAllDonations()
        .count { it.status == StatusType.DISPONIVEL }
        .toString()

fun getTotalDeDoacoes(): String =
    donations.size.toString()

