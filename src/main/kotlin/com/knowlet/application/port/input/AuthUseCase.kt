package com.knowlet.application.port.input

import com.knowlet.domain.model.User

/**
 * Register new user
 */
interface RegisterUseCase {
    fun register(email: String, password: String, name: String? = null): Result<User>
}

/**
 * Authentication (login)
 */
interface LoginUseCase {
    fun login(email: String, password: String): Result<String> // Возвращает токен
}

/**
 * Logout
 */
interface LogoutUseCase {
    fun logout(token: String): Result<Unit>
}

/**
 * Update token
 */
interface RefreshTokenUseCase {
    fun refreshToken(refreshToken: String): Result<String>
}

/**
 * Password reset
 */
interface PasswordResetUseCase {
    fun requestPasswordReset(email: String): Result<Unit>
    fun confirmPasswordReset(token: String, newPassword: String): Result<Unit>
}

/**
 * Change password (for auth users)
 */
interface ChangePasswordUseCase {
    fun changePassword(userId: String, oldPassword: String, newPassword: String): Result<Unit>
}

/**
 * Verification email
 */
interface EmailVerificationUseCase {
    fun sendVerificationEmail(userId: String): Result<Unit>
    fun verifyEmail(token: String): Result<Unit>
}
