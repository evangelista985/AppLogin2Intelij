package br.sp.etec.basilides.autenticacao.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class UsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
    var nome: String? = null
    var email: String? = null
    var telefone: String? = null
    var senha: String? = null
    var cpf: String? = null
    var cep: String? = null
    var endereco: String? = null
    var numero: String? = null
    var bairro: String? = null
    var cidade: String? = null
    var estado: String? = null
}
