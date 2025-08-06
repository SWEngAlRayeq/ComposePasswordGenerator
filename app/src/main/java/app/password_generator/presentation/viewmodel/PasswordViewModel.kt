package app.password_generator.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.password_generator.domain.model.Password
import app.password_generator.domain.usecase.GetPasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PasswordViewModel @Inject constructor(
    private val useCase: GetPasswordUseCase
) : ViewModel() {

    var password by mutableStateOf<Password?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    init {
        fetchPassword()
    }

    fun fetchPassword() {
        viewModelScope.launch {
            isLoading = true
            error = null
            try {
                password = useCase()
            } catch (e: Exception) {
                error = e.message
            }
            isLoading = false
        }
    }
}