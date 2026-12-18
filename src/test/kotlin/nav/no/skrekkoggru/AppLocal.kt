package nav.no.skrekkoggru

import io.ktor.server.application.Application
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer

private fun Application.module() {
    setUpRoutes(object : Meldingstjeneste {
        override fun isHealthy(): Boolean {
            return true
        }
    })
}

fun main() {
    embeddedServer(factory = CIO, port = 8080, module = Application::module).start(wait = true)
}