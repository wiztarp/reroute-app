package br.com.fiap.reroute.model;

data class Donation(
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val address: String = "",
    val size: SizeType = SizeType.Indefinido,
    val status: StatusType = StatusType.INDEFINIDO,
    val showButton: Boolean = true
)



