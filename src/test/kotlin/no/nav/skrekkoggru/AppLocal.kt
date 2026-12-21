package no.nav.skrekkoggru

import java.io.File
import io.ktor.server.application.Application
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer
import io.ktor.server.http.content.staticFiles
import io.ktor.server.routing.routing

private fun Application.module() {
    routing { staticFiles("/", File("src/main/resources/static")) }
    setUpRoutes(DummyMeldingstjeneste())
}

fun main() {
    embeddedServer(factory = CIO, port = 8080, module = Application::module).start(wait = true)
}

private class DummyMeldingstjeneste : Meldingstjeneste {
    override fun isHealthy(): Boolean {
        return true
    }

    override fun send(melding: String) {
        println("Later som vi sender melding: $melding")
    }
}