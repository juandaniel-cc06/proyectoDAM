package com.teachingexplorer.app.data.model


// JSON que envía el servidor cuando una petición falla
data class ApiError(
    val message: String? = null
)