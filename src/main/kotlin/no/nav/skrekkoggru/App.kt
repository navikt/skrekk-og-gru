package no.nav.skrekkoggru

import io.ktor.server.application.Application
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer
import io.ktor.server.http.content.staticResources
import io.ktor.server.routing.routing
import no.nav.skrekkoggru.kafka.Kafka

private fun Application.module() {
    routing { staticResources("/", "static") }
    setUpRoutes(Kafka())
}

fun main() {
    embeddedServer(factory = CIO, port = 8080, module = Application::module).start(wait = true)
}