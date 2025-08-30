package br.com.luizcanassa.pocauthorizationserver.repositories

import br.com.luizcanassa.pocauthorizationserver.domain.entities.ClientEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface ClientRepository : JpaRepository<ClientEntity, Long> {
    fun findByClientId(clientId: String): Optional<ClientEntity>
}