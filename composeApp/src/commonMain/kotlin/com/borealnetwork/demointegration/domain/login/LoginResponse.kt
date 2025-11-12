package com.borealnetwork.demointegration.domain.login

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val access_token: String?,
    val expires_in: Int?,
    val token_type: String?,
)