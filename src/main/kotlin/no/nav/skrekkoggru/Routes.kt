package no.nav.skrekkoggru

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.request.receiveText
import io.ktor.server.routing.routing
import io.ktor.server.routing.Route
import io.ktor.server.routing.route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.response.respondText
import io.ktor.server.response.respond
import mu.KotlinLogging
import org.slf4j.MarkerFactory

private val logger = KotlinLogging.logger {}
private val teamLogs = MarkerFactory.getMarker("TEAM_LOGS")

fun Application.setUpRoutes(meldingstjeneste: Meldingstjeneste) {
    routing {
        internalNaisRoutes(meldingstjeneste)
        sendeMeldingRoutes(meldingstjeneste)
    }
}

fun Route.sendeMeldingRoutes(meldingstjeneste: Meldingstjeneste) {
    // todo: authenticate
    route("api") {
        post("/sendeMelding") {
            logger.info { "Poster melding til kafka" }
            val melding = call.receiveText()
            logger.info(marker = teamLogs) { "Poster melding til kafka: $melding" }
            meldingstjeneste.send(melding)
            call.respondText("Melding sendt til kafka")
        }
    }
}

fun Route.internalNaisRoutes(meldingstjeneste: Meldingstjeneste) {
    route("internal") {
        get("/isAlive") {
            call.respondText("ALIVE")
        }
        get("/isReady") {
            if (meldingstjeneste.isHealthy()) {
                call.respondText("READY")
            } else {
                call.respond(
                    HttpStatusCode.ServiceUnavailable, "Can't reach kafka, service is down"
                )
            }
        }
        get("/metrics") {
            call.respondText(Metrikker.register.scrape())
        }
    }
}