package com.teachingexplorer.app.data.model

// Planes que puede contratar un profesor
enum class Plan(val valor: String) {
    BASICO("basico"),
    PRO("pro"),
    PREMIUM("premium");

    companion object {
        // Devuelve null si el texto no corresponde a ningún plan conocido
        fun desde(valor: String?): Plan? = entries.firstOrNull { it.valor == valor }
    }
}

data class Suscripcion(
    val id: Int,
    val plan: String,
    val estado: String,
    // El límite lo decide el servidor y null significa que no tiene límite
    val limiteCursos: Int? = null
)