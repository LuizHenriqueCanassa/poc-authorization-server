package br.com.luizcanassa.pocauthorizationserver.config

import br.com.luizcanassa.pocauthorizationserver.repositories.ClientRepository
import br.com.luizcanassa.pocauthorizationserver.repositories.CustomRegisteredClientRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.core.annotation.Order
import org.springframework.security.config.Customizer
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository
import org.springframework.security.oauth2.server.authorization.config.annotation.web.configurers.OAuth2AuthorizationServerConfigurer
import org.springframework.security.web.SecurityFilterChain

@EnableWebSecurity
@Configuration
class SecurityConfig {

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        return BCryptPasswordEncoder()
    }

    @Bean
    @Order(1)
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        val authorizationServerConfigurer = OAuth2AuthorizationServerConfigurer.authorizationServer()

        http
            .with(OAuth2AuthorizationServerConfigurer.authorizationServer(), Customizer.withDefaults())

        return http.build()
    }

    @Bean
    @Primary
    fun registeredClientRepository(clientRepository: ClientRepository): RegisteredClientRepository {
        return CustomRegisteredClientRepository(clientRepository)
    }
}