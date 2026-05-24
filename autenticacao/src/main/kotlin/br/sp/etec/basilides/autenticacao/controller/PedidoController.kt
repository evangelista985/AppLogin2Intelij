package br.sp.etec.basilides.autenticacao.controller

import br.sp.etec.basilides.autenticacao.entity.PedidoEntity
import br.sp.etec.basilides.autenticacao.repository.PedidoRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.*

@CrossOrigin(origins = ["*"])
@Controller
class PedidoController {

    @Autowired
    var repository: PedidoRepository? = null

    // Criar novo pedido
    @PostMapping("/pedidos")
    fun criarPedido(@RequestBody pedido: PedidoEntity): ResponseEntity<PedidoEntity> {
        val salvo = repository?.save(pedido)
        return ResponseEntity.ok(salvo)
    }

    // Listar todos os pedidos de um usuário
    @GetMapping("/pedidos/usuario/{usuarioId}")
    fun listarPorUsuario(@PathVariable usuarioId: Long): ResponseEntity<List<PedidoEntity>> {
        val pedidos = repository?.findByUsuarioId(usuarioId) ?: emptyList()
        return ResponseEntity.ok(pedidos)
    }

    // Listar pedidos por status (aberto ou pagos)
    @GetMapping("/pedidos/usuario/{usuarioId}/status/{status}")
    fun listarPorStatus(
        @PathVariable usuarioId: Long,
        @PathVariable status: String
    ): ResponseEntity<List<PedidoEntity>> {
        val pedidos = repository?.findByUsuarioIdAndStatus(usuarioId, status) ?: emptyList()
        return ResponseEntity.ok(pedidos)
    }

    // Atualizar status de rastreio
    @PutMapping("/pedidos/{id}/rastreio/{statusRastreio}")
    fun atualizarRastreio(
        @PathVariable id: Long,
        @PathVariable statusRastreio: Int
    ): ResponseEntity<PedidoEntity> {
        val pedido = repository?.findById(id)?.orElse(null)
            ?: return ResponseEntity.notFound().build()
        pedido.statusRastreio = statusRastreio
        return ResponseEntity.ok(repository?.save(pedido))
    }

    // Listar todos os pedidos (admin)
    @GetMapping("/pedidos")
    fun listarTodos(): ResponseEntity<List<PedidoEntity>> {
        return ResponseEntity.ok(repository?.findAll() ?: emptyList())
    }
}
