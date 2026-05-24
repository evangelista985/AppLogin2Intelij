package br.sp.etec.basilides.autenticacao.repository

import br.sp.etec.basilides.autenticacao.entity.UsuarioEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UsuarioRepository : JpaRepository<UsuarioEntity, Long> {
    fun findByEmail(email: String): UsuarioEntity?
    fun findByEmailAndSenha(email: String, senha: String): UsuarioEntity?
}
