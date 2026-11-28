package cl.gestionventas.api

/**
 * Catálogo en memoria con datos ficticios. Los ids coinciden con los que
 * la app carga en Room la primera vez, así la sincronización solo actualiza.
 */
object CatalogoRepositorio {

    private val convenios = listOf(
        Convenio(1, "Limpieza dental", "Dental", "Profilaxis y destartraje", 5.0),
        Convenio(2, "Ortodoncia inicial", "Dental", "Evaluación y primer control", 7.5),
        Convenio(3, "Mantención 10.000 km", "Automotriz", "Cambio de aceite y filtros", 4.0),
        Convenio(4, "Alineación y balanceo", "Automotriz", "Cuatro ruedas", 3.5),
        Convenio(5, "Consulta veterinaria", "Veterinaria", "Control general mascota", 6.0),
        Convenio(6, "Vacuna antirrábica", "Veterinaria", "Dosis anual", 5.5),
        Convenio(7, "Blanqueamiento dental", "Dental", "Sesión en clínica", 8.0),
        Convenio(8, "Revisión técnica", "Automotriz", "Pre revisión y trámite", 4.5)
    )

    private val estados = listOf(
        Estado("BORRADOR", "Borrador", editablePorVendedor = true),
        Estado("EN_REVISION", "En revisión", editablePorVendedor = false),
        Estado("VALIDADA", "Validada", editablePorVendedor = false),
        Estado("OBSERVADA", "Observada", editablePorVendedor = true),
        Estado("RECHAZADA", "Rechazada", editablePorVendedor = false)
    )

    /** Lista los convenios activos; si se indica [categoria] filtra por ella (sin importar mayúsculas). */
    fun convenios(categoria: String? = null): List<Convenio> =
        convenios.filter { it.activo }
            .filter { categoria.isNullOrBlank() || it.categoria.equals(categoria.trim(), ignoreCase = true) }

    fun convenio(id: Long): Convenio? = convenios.firstOrNull { it.id == id }

    fun categorias(): List<String> = convenios.map { it.categoria }.distinct().sorted()

    fun estados(): List<Estado> = estados
}
