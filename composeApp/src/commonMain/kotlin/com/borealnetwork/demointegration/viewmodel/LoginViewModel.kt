package com.borealnetwork.demointegration.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.borealnetwork.demointegration.domain.login.LoginResponse
import com.borealnetwork.kmmuicore.domain.base.CUViewModel
import com.borealnetwork.kmmuicore.network.core.CUUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow


class LoginViewModel : CUViewModel() {

    // UI's states
    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set

    //UI's Events
    fun onEmailChange(): (String) -> Unit = { email = it }

    fun onPasswordChange(): (String) -> Unit = { password = it }

    fun logIn(): () -> Unit = { println("Log In generated for $email and password $password") }

    private val _stateLoginStatus =
        MutableStateFlow<CUUiState<LoginResponse?>>(CUUiState.None)
    val stateLoginStatus = _stateLoginStatus.asStateFlow()


    fun executeLogin(
        mock: Boolean = true
    ) {
        fetchData(_stateLoginStatus) {
            delay(2000)
            flow {
                emit(
                    CUUiState.Success(
                        LoginResponse(
                            access_token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJodHRwOi8vbG9jYWxob3N0OjgwMDAvYXBpL2xvZ2lrIiwiaWF0IjoxNzU5NzkxODM4LCJleHAiOjE3NTk3OTI0MzgsIm5iZiI6MTc1OTc5MTgzOCwianRpIjoiT0Q1TkgwZTJhSHIwTEU5ZiIsInN1YiI6IjEiLCJwcnYiOiIyM2JkNWM4OTQ5ZjYwMGFkYjM5ZTcwMWM0MDA4NzJkYjdhNTk3NmY3In0.0jITcDiHpcaN4xAqErcrUJ9GX4S0yAyVCDWpXknXktA",
                            expires_in = 600,
                            token_type = "bearer"
                        )
                    )
                )
            }
        }
    }

}