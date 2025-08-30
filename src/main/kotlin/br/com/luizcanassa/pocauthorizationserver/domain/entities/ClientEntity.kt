package br.com.luizcanassa.pocauthorizationserver.domain.entities

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "clients")
data class ClientEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,
    val clientId: String,
    val clientName: String,
    val clientSecret: String,
    val scope: String,
)