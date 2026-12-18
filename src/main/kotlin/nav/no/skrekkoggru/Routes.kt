package nav.no.skrekkoggru

import io.ktor.server.application.Application
import io.ktor.server.http.content.staticResources
import io.ktor.server.routing.routing
import io.ktor.server.routing.Route
import io.ktor.server.routing.route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.response.respondText
import io.ktor.server.response.respond

fun Application.setUpRoutes(kafka: Kafka) {
    routing {
        staticResources("/", "static")
        internalNaisRoutes(kafka)
        sendeMeldingRoutes()
    }
}

fun Route.sendeMeldingRoutes() {
    // todo: authenticate
    route("api") {
        post("/sendeMelding") {
            call.respondText("Her burde vi nok ha implementert en kafka-integrasjon")
        }
    }
}

fun Route.internalNaisRoutes(kafka: Kafka) {
    route("internal") {
        get("/isAlive") {
            call.respondText("ALIVE")
        }
        get("/isReady") {
            if (kafka.isHealthy()) {
                call.respondText("ALIVE")
            } else {
                call.respond(
                    io.ktor.http.HttpStatusCode.ServiceUnavailable, "Can't reach kafka, service is down"
                )
            }
        }
        get("/metrics") {
            call.respondText(Metrikker.register.scrape())
        }
    }
}