# GestionVentas-API · Microservicio de catálogo

Microservicio del proyecto **Gestión de Ventas** (Caso 004D – DSY1105 Desarrollo de Aplicaciones Móviles).
Entrega a la app móvil el catálogo de **convenios/servicios** con su porcentaje de comisión y los **estados** de una venta.

Hecho en **Kotlin + Ktor 3** (Netty, kotlinx.serialization). Solo expone endpoints **GET**.

App móvil que lo consume: https://github.com/rcornejoc23/Parcial3_AplicacionesMoviles

## Integrantes

| Integrante | GitHub |
|---|---|
| Renato Cornejo | [@rcornejoc23](https://github.com/rcornejoc23) |
| Eliot Ibacache | |

## Endpoints

| Método | Ruta | Respuesta |
|---|---|---|
| GET | `/` | Nombre, versión y lista de endpoints |
| GET | `/api/convenios` | Convenios activos |
| GET | `/api/convenios?categoria=Dental` | Convenios de una categoría (sin importar mayúsculas) |
| GET | `/api/convenios/{id}` | Un convenio; `404` si no existe, `400` si el id no es numérico |
| GET | `/api/categorias` | Categorías disponibles |
| GET | `/api/estados` | Estados del flujo: BORRADOR, EN_REVISION, VALIDADA, OBSERVADA, RECHAZADA |

Ejemplo, `GET /api/convenios/1`:

```json
{
    "id": 1,
    "nombre": "Limpieza dental",
    "categoria": "Dental",
    "descripcion": "Profilaxis y destartraje",
    "porcentajeComision": 5.0
}
```

Los errores también responden en JSON: `{ "error": "No existe el convenio 99" }`.

## Pasos para ejecutar

Requisito: JDK 21 o superior. Sirve el que trae Android Studio.

```bash
./gradlew run
```

El servicio queda en `http://localhost:8080`. Para probarlo, abre http://localhost:8080/api/convenios en el navegador.

- **Desde el emulador de Android**, la app lo alcanza en `http://10.0.2.2:8080/`.
- **Desde un teléfono real**, en la misma red Wi-Fi, usa `http://<IP-del-computador>:8080/`.
- Para cambiar el puerto: `PORT=9090 ./gradlew run`.

## Pruebas

```bash
./gradlew test
```

`RutasTest` comprueba con el motor de pruebas de Ktor que:
- se listan todos los convenios;
- el filtro por categoría funciona;
- se obtiene un convenio por id;
- un convenio inexistente responde 404 y un id inválido 400;
- se entregan los cinco estados en orden.

## Estructura

```
src/main/kotlin/cl/gestionventas/api/
├── Application.kt          Servidor Netty, JSON, manejo de errores
├── Rutas.kt                Endpoints GET
├── CatalogoRepositorio.kt  Datos ficticios en memoria
└── Modelos.kt              Convenio, Estado, ErrorRespuesta, InfoServicio
src/test/kotlin/.../RutasTest.kt
```

Los ids de los convenios coinciden con los datos iniciales de la app, así que al sincronizar la app actualiza los existentes y agrega los nuevos.
