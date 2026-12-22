package com.example.practicahilt22n.domain.model.userModel

data class RegistroRequest(
    val username: String,
    val password: String,
    val email: String,
    val nombre: String,
    val publicKey: String? = null,
    val publicKeySignature : String? = null
)
