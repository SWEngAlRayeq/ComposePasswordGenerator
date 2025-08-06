package app.password_generator.data.repo_impl

import app.password_generator.data.remote.PasswordApi
import app.password_generator.domain.model.Password
import app.password_generator.domain.repo.PasswordRepository
import javax.inject.Inject

class PasswordRepositoryImpl @Inject constructor(
    private val api: PasswordApi
): PasswordRepository{
    override suspend fun getPassword(): Password {
        return api.getPassword().first().toPassword()
    }
}