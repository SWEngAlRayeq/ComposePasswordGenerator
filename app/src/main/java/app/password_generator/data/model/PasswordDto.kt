package app.password_generator.data.model

import app.password_generator.domain.model.Password

data class PasswordDto(
    val password: String
){
    fun toPassword(): Password {
        return Password(password)
    }
}
