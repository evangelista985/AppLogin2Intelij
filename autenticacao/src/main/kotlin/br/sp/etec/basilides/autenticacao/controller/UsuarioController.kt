package br.sp.etec.basilides.autenticacao.controller

import br.sp.etec.basilides.autenticacao.entity.UsuarioEntity
import br.sp.etec.basilides.autenticacao.repository.UsuarioRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
@CrossOrigin(origins = ["*"])
@Controller("/cadastrar")
class UsuarioController {
    @Autowired
    var repository: UsuarioRepository? = null
    @PostMapping("/cadastrar")
    fun cadastrarUsuario(@RequestBody user: UsuarioEntity): ResponseEntity<UsuarioEntity> {
       var usuario =  repository?.save(user)
        return ResponseEntity.ok().body(usuario)
    }

    @GetMapping("/usuarios")
    fun listarUsuario(): ResponseEntity<List<UsuarioEntity>> {
        return ResponseEntity.ok(repository?.findAll())
    }

    @GetMapping("/usuarios/{email}")
    fun findByEmail(email: String): ResponseEntity<UsuarioEntity> {
        return ResponseEntity.ok(repository?.findByEmail(email))
    }
    @PostMapping("/login")
    fun login(@RequestBody user: UsuarioEntity): ResponseEntity<Any> {
        val usuario = repository?.findByEmail(user.email?:"")
        return if (usuario != null && usuario.senha == user.senha) {
            ResponseEntity.ok(usuario)
        } else {
            ResponseEntity.status(401).body(mapOf("erro" to "E-mail ou senha inválidos"))
        }
    }

}