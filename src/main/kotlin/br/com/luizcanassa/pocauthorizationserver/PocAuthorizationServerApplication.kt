package br.com.luizcanassa.pocauthorizationserver

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class PocAuthorizationServerApplication

fun main(args: Array<String>) {
	runApplication<PocAuthorizationServerApplication>(*args)
}
