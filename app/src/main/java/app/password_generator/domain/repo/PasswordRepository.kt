package app.password_generator.domain.repo

import app.password_generator.domain.model.Password

interface PasswordRepository {
    suspend fun getPassword(): Password
}