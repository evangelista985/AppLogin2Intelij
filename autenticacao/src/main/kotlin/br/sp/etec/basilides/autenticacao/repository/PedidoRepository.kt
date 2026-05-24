package br.sp.etec.basilides.autenticacao.repository

import br.sp.etec.basilides.autenticacao.entity.PedidoEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PedidoRepository : JpaRepository<PedidoEntity, Long> {
    fun findByUsuarioId(usuarioId: Long): List<PedidoEntity>
    fun findByUsuarioIdAndStatus(usuarioId: Long, status: String): List<PedidoEntity>
}
