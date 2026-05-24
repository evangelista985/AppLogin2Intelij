package br.sp.etec.basilides.autenticacao.entity

import jakarta.persistence.*
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Entity
class PedidoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    var usuarioId: Long? = null
    var nomeUsuario: String? = null

    @Column(columnDefinition = "TEXT")
    var itens: String? = null // JSON com os itens do pedido

    var subtotal: Double? = null
    var frete: Double? = null
    var total: Double? = null
    var formaPagamento: String? = null

    @Column(columnDefinition = "TEXT")
    var endereco: String? = null

    var status: String? = "pagos" // "aberto" ou "pagos"

    var dataPedido: String? = LocalDateTime.now()
        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))

    // Status de rastreio: 0=Preparação, 1=Transportadora, 2=Entregue
    var statusRastreio: Int? = 0
}
