package cl.gestionventas.api

import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.testApplication
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class RutasTest {

    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun listaTodosLosConvenios() = testApplication {
        application { modulo() }
        val respuesta = client.get("/api/convenios")
        assertEquals(HttpStatusCode.OK, respuesta.status)
        val convenios = json.decodeFromString<List<Convenio>>(respuesta.bodyAsText())
        assertEquals(8, convenios.size)
    }

    @Test
    fun filtraConveniosPorCategoria() = testApplication {
        application { modulo() }
        val convenios = json.decodeFromString<List<Convenio>>(
            client.get("/api/convenios?categoria=dental").bodyAsText()
        )
        assertTrue(convenios.isNotEmpty())
        assertTrue(convenios.all { it.categoria == "Dental" })
    }

    @Test
    fun devuelveUnConvenioPorId() = testApplication {
        application { modulo() }
        val convenio = json.decodeFromString<Convenio>(client.get("/api/convenios/1").bodyAsText())
        assertEquals("Limpieza dental", convenio.nombre)
        assertEquals(5.0, convenio.porcentajeComision)
    }

    @Test
    fun convenioInexistenteDevuelve404() = testApplication {
        application { modulo() }
        assertEquals(HttpStatusCode.NotFound, client.get("/api/convenios/999").status)
        assertEquals(HttpStatusCode.BadRequest, client.get("/api/convenios/abc").status)
    }

    @Test
    fun listaLosCincoEstados() = testApplication {
        application { modulo() }
        val estados = json.decodeFromString<List<Estado>>(client.get("/api/estados").bodyAsText())
        assertEquals(listOf("BORRADOR", "EN_REVISION", "VALIDADA", "OBSERVADA", "RECHAZADA"), estados.map { it.codigo })
    }
}
