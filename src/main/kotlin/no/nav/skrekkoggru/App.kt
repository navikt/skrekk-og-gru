package no.nav.skrekkoggru

import io.ktor.server.application.Application
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer
import io.ktor.server.http.content.staticResources
import io.ktor.server.routing.routing
import mu.KotlinLogging
import no.nav.skrekkoggru.kafka.Kafka
import org.slf4j.MarkerFactory

private val logger = KotlinLogging.logger { }
private val teamLogs = MarkerFactory.getMarker("TEAM_LOGS")

private fun Application.module() {
    logger.info { "Starter opp skrekk og gru!" }
    logger.info(marker = teamLogs) { "Starter opp skrekk og gru!" }
    routing { staticResources("/", "static") }
    setUpRoutes(Kafka())
}

fun main() {
    embeddedServer(factory = CIO, port = 8080, module = Application::module).start(wait = true)
}