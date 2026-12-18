package nav.no.skrekkoggru

import java.io.File
import io.ktor.server.application.Application
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer
import io.ktor.server.http.content.staticFiles
import io.ktor.server.routing.routing

private fun Application.module() {
    routing { staticFiles("/", File("src/main/resources/static")) }
    setUpRoutes(object : Meldingstjeneste {
        override fun isHealthy(): Boolean {
            return true
        }
    })
}

fun main() {
    embeddedServer(factory = CIO, port = 8080, module = Application::module).start(wait = true)
}