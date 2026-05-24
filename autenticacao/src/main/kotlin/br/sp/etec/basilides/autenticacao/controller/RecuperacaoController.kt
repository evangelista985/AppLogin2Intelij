package br.sp.etec.basilides.autenticacao.controller

import br.sp.etec.basilides.autenticacao.repository.UsuarioRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.mail.MailSender
import org.springframework.mail.SimpleMailMessage
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.concurrent.ConcurrentHashMap
import kotlin.random.Random

@CrossOrigin(origins = ["*"])
@RestController
class RecuperacaoController {

    @Autowired
    lateinit var mailSender: MailSender

    @Autowired
    lateinit var usuarioRepository: UsuarioRepository

    private val codigos = ConcurrentHashMap<String, String>()

    // ── Recuperação de senha ──────────────────────────────────────────────────

    @PostMapping("/recuperar-senha/solicitar")
    fun solicitarCodigo(@RequestBody body: Map<String, String>): ResponseEntity<Map<String, String>> {
        val email = body["email"] ?: return ResponseEntity.badRequest()
            .body(mapOf("erro" to "Email não informado"))

        val usuario = usuarioRepository.findByEmail(email)
            ?: return ResponseEntity.badRequest()
                .body(mapOf("erro" to "Email não encontrado"))

        val codigo = Random.nextInt(100000, 999999).toString()
        codigos[email] = codigo

        val mensagem = SimpleMailMessage()
        mensagem.setTo(email)
        mensagem.subject = "🌿 Pura Essência - Código de Recuperação"
        mensagem.text = """
            Olá, ${usuario.nome}!
            
            Seu código para redefinir a senha é:
            
            $codigo
            
            Este código é válido por 10 minutos.
            Se não foi você que solicitou, ignore este email.
            
            Equipe Pura Essência 🌿
        """.trimIndent()

        mailSender.send(mensagem)

        return ResponseEntity.ok(mapOf("mensagem" to "Código enviado para $email"))
    }

    @PostMapping("/recuperar-senha/redefinir")
    fun redefinirSenha(@RequestBody body: Map<String, String>): ResponseEntity<Map<String, String>> {
        val email     = body["email"]     ?: return ResponseEntity.badRequest().body(mapOf("erro" to "Email não informado"))
        val codigo    = body["codigo"]    ?: return ResponseEntity.badRequest().body(mapOf("erro" to "Código não informado"))
        val novaSenha = body["novaSenha"] ?: return ResponseEntity.badRequest().body(mapOf("erro" to "Nova senha não informada"))

        val codigoSalvo = codigos[email]
            ?: return ResponseEntity.badRequest().body(mapOf("erro" to "Nenhum código solicitado para este email"))

        if (codigo != codigoSalvo)
            return ResponseEntity.badRequest().body(mapOf("erro" to "Código inválido"))

        val usuario = usuarioRepository.findByEmail(email)
            ?: return ResponseEntity.badRequest().body(mapOf("erro" to "Usuário não encontrado"))

        usuario.senha = novaSenha
        usuarioRepository.save(usuario)
        codigos.remove(email)

        return ResponseEntity.ok(mapOf("mensagem" to "Senha redefinida com sucesso!"))
    }

    // ── Confirmação de pedido ─────────────────────────────────────────────────

    @PostMapping("/pedidos/confirmar-email")
    fun confirmarPedido(@RequestBody body: Map<String, String>): ResponseEntity<Map<String, String>> {
        val email         = body["email"]         ?: return ResponseEntity.badRequest().body(mapOf("erro" to "Email não informado"))
        val nomeUsuario   = body["nomeUsuario"]   ?: "Cliente"
        val numeroPedido  = body["numeroPedido"]  ?: "-"
        val itens         = body["itens"]         ?: "-"
        val subtotal      = body["subtotal"]      ?: "0,00"
        val frete         = body["frete"]         ?: "0,00"
        val total         = body["total"]         ?: "0,00"
        val formaPagamento = body["formaPagamento"] ?: "-"
        val endereco      = body["endereco"]      ?: "-"

        val mensagem = SimpleMailMessage()
        mensagem.setTo(email)
        mensagem.subject = "🌿 Pura Essência - Pedido #$numeroPedido Confirmado!"
        mensagem.text = """
            Olá, $nomeUsuario!
            
            Seu pedido foi confirmado e já está em preparação! 📦
            
            ════════════════════════════════
            📋 RESUMO DO PEDIDO #$numeroPedido
            ════════════════════════════════
            
            🛍️ Itens: $itens
            
            💰 Subtotal:  R$ $subtotal
            📦 Frete:     R$ $frete
            ✅ Total:     R$ $total
            
            💳 Forma de pagamento: $formaPagamento
            📍 Endereço de entrega: $endereco
            
            ════════════════════════════════
            
            Você pode acompanhar o status do seu pedido
            diretamente no app em "Meus Pedidos".
            
            Obrigado por comprar na Pura Essência! 🌿
            
            Atenciosamente,
            Equipe Pura Essência
        """.trimIndent()

        mailSender.send(mensagem)

        return ResponseEntity.ok(mapOf("mensagem" to "Email de confirmação enviado!"))
    }
}
