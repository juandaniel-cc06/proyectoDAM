package com.teachingexplorer.app.data.remote

import com.teachingexplorer.app.data.local.SessionManager
import okhttp3.Interceptor
import okhttp3.Response

// Añade el token de sesión a las peticiones que lo necesitan
class AuthInterceptor(private val sessionManager: SessionManager) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val peticion = chain.request()
        val token = sessionManager.token

        // Login y registro son públicos y un token caducado podría hacer que fallaran
        val esPublica = peticion.url.encodedPath.startsWith("/api/auth/")

        if (token == null || esPublica) {
            return chain.proceed(peticion)
        }

        val peticionConToken = peticion.newBuilder()
            .header("Authorization", "Bearer $token")
            .build()

        return chain.proceed(peticionConToken)
    }
}