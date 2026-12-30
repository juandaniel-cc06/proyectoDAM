package com.teachingexplorer.app.data.model

// Estados por los que pasa una inscripción
enum class EstadoInscripcion(val valor: String) {
    PENDIENTE_PAGO("pendiente_pago"),
    ACTIVA("activa"),
    RECHAZADA("rechazada");

    companion object {
        // Devuelve null si el texto no corresponde a ningún estado conocido
        fun desde(valor: String?): EstadoInscripcion? = entries.firstOrNull { it.valor == valor }
    }
}

data class Inscripcion(
    val id: Int,
    val cursoId: Int,
    val cursoTitulo: String,
    val estudianteNombre: String,
    val estado: String,
    val progreso: Int,
    val referenciaPago: String? = null
)

// Decisión del profesor sobre un pago: "activa" o "rechazada"
data class ValidarInscripcionRequest(
    val estado: String
)