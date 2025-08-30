package br.com.luizcanassa.pocauthorizationserver.repositories

import org.springframework.security.oauth2.core.AuthorizationGrantType
import org.springframework.security.oauth2.core.ClientAuthenticationMethod
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository
import org.springframework.stereotype.Component
import java.util.*

@Component
class CustomRegisteredClientRepository(
    private val clientRepository: ClientRepository
) : RegisteredClientRepository {
    override fun save(registeredClient: RegisteredClient?) {
        TODO("Not yet implemented")
    }

    override fun findById(id: String?): RegisteredClient? {
        TODO("Not yet implemented")
    }

    override fun findByClientId(clientId: String): RegisteredClient? {
        val findByClientId = clientRepository.findByClientId(clientId)

        if (!findByClientId.isPresent) return null

        val client = findByClientId.get()

        return RegisteredClient.withId(UUID.randomUUID().toString())
            .clientId(client.clientId)
            .clientName(client.clientName)
            .clientSecret(client.clientSecret)
            .scope(client.scope)
            .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
            .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_POST)
            .build()
    }
}