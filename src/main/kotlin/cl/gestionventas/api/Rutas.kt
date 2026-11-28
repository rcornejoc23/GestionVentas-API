package cl.gestionventas.api

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import io.ktor.server.routing.routing

/** Endpoints del microservicio. Todos son GET (solo lectura). */
fun Application.configurarRutas() {
    routing {
        get("/") {
            call.respond(
                InfoServicio(
                    servicio = "Gestión de Ventas - Catálogo",
                    version = "1.0.0",
                    endpoints = listOf(
                        "GET /api/convenios",
                        "GET /api/convenios?categoria={categoria}",
                        "GET /api/convenios/{id}",
                        "GET /api/categorias",
                        "GET /api/estados"
                    )
                )
            )
        }

        route("/api") {
            get("/convenios") {
                val categoria = call.request.queryParameters["categoria"]
                call.respond(CatalogoRepositorio.convenios(categoria))
            }

            get("/convenios/{id}") {
                val id = call.parameters["id"]?.toLongOrNull()
                if (id == null) {
                    call.respond(HttpStatusCode.BadRequest, ErrorRespuesta("El id debe ser numérico"))
                    return@get
                }
                val convenio = CatalogoRepositorio.convenio(id)
                if (convenio == null) {
                    call.respond(HttpStatusCode.NotFound, ErrorRespuesta("No existe el convenio $id"))
                } else {
                    call.respond(convenio)
                }
            }

            get("/categorias") {
                call.respond(CatalogoRepositorio.categorias())
            }

            get("/estados") {
                call.respond(CatalogoRepositorio.estados())
            }
        }
    }
}
