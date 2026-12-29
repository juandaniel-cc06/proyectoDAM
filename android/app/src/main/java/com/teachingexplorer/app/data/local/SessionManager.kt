package com.teachingexplorer.app.data.local

import android.content.Context
import com.teachingexplorer.app.data.model.Rol


 // * Se encarga de guardar la sesión (token y rol) en el almacenamiento privado de la app.

class SessionManager(context: Context) {

    // applicationContext evita retener una Activity en memoria
    private val preferencias = context.applicationContext
        .getSharedPreferences(NOMBRE_ARCHIVO, Context.MODE_PRIVATE)

    val token: String?
        get() = preferencias.getString(CLAVE_TOKEN, null)

    val rol: Rol?
        get() = Rol.desde(preferencias.getString(CLAVE_ROL, null))

    val haySesion: Boolean
        get() = token != null

    fun guardarSesion(token: String, rol: Rol) {
        preferencias.edit()
            .putString(CLAVE_TOKEN, token)
            .putString(CLAVE_ROL, rol.valor)
            .apply()
    }

    fun cerrarSesion() {
        preferencias.edit().clear().apply()
    }

    private companion object {
        const val NOMBRE_ARCHIVO = "sesion"
        const val CLAVE_TOKEN = "token"
        const val CLAVE_ROL = "rol"
    }
}