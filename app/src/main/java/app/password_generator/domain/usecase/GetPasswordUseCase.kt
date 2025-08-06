package app.password_generator.domain.usecase

import app.password_generator.domain.model.Password
import app.password_generator.domain.repo.PasswordRepository
import javax.inject.Inject

class GetPasswordUseCase @Inject constructor(
    private val passwordRepository: PasswordRepository
) {
    suspend operator fun invoke(): Password = passwordRepository.getPassword()
}