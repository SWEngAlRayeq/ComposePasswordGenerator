package app.password_generator.data.remote

import app.password_generator.data.model.PasswordDto
import retrofit2.http.GET

interface PasswordApi {

    @GET("api")
    suspend fun getPassword(): List<PasswordDto>

}