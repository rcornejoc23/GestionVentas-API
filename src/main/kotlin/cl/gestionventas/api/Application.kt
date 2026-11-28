package cl.gestionventas.api

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.calllogging.CallLogging
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.response.respond
import kotlinx.serialization.json.Json

fun main() {
    val puerto = System.getenv("PORT")?.toIntOrNull() ?: 8080
    // 0.0.0.0 para que lo alcance el emulador (10.0.2.2) o un teléfono en la misma red
    embeddedServer(Netty, port = puerto, host = "0.0.0.0", module = Application::modulo)
        .start(wait = true)
}

fun Application.modulo() {
    install(ContentNegotiation) {
        json(Json { prettyPrint = true })
    }
    install(CallLogging)
    install(StatusPages) {
        status(HttpStatusCode.NotFound) { call, _ ->
            call.respond(HttpStatusCode.NotFound, ErrorRespuesta("Ruta no encontrada"))
        }
        exception<Throwable> { call, causa ->
            call.respond(HttpStatusCode.InternalServerError, ErrorRespuesta(causa.message ?: "Error interno"))
        }
    }
    configurarRutas()
}
