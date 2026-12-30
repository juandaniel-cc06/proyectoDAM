package com.teachingexplorer.app.data.model

// Curso tal como lo devuelve el servidor
data class Curso(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val nivel: String,
    val modalidad: String,
    val duracion: String,
    val idioma: String,
    val precio: Double,
    val estado: String,
    val profesorNombre: String,
    val bannerUrl: String? = null,
    val mapaUrl: String? = null,
    // Estado de la inscripción del usuario actual, null cuando no está inscrito
    val estadoInscripcion: String? = null,
    // Porcentaje completado de los cursos en los que se está inscrito
    val progreso: Int? = null
)

// Datos que son modificables para crear o editar un curso
data class CursoRequest(
    val titulo: String,
    val descripcion: String,
    val nivel: String,
    val modalidad: String,
    val duracion: String,
    val idioma: String,
    val precio: Double,
    val estado: String,
    val bannerUrl: String? = null,
    val mapaUrl: String? = null
)