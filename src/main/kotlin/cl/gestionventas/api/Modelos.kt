package cl.gestionventas.api

import kotlinx.serialization.Serializable

/** Convenio o servicio que puede vender un vendedor. El porcentaje define su comisión. */
@Serializable
data class Convenio(
    val id: Long,
    val nombre: String,
    val categoria: String,
    val descripcion: String,
    val porcentajeComision: Double,
    val activo: Boolean = true
)

/** Estado posible de una venta dentro del flujo de validación. */
@Serializable
data class Estado(
    val codigo: String,
    val descripcion: String,
    val editablePorVendedor: Boolean
)

/** Respuesta de error en formato JSON. */
@Serializable
data class ErrorRespuesta(val error: String)

/** Información básica del servicio (GET /). */
@Serializable
data class InfoServicio(
    val servicio: String,
    val version: String,
    val endpoints: List<String>
)
