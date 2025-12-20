package com.knowlet.application.service

import com.knowlet.application.port.input.UserUseCase
import com.knowlet.application.port.output.UserRepositoryPort
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.User
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.util.*

@Service
@Transactional
class UserService(
    private val userRepository: UserRepositoryPort,
) : UserUseCase {
    override fun createUser(command: UserUseCase.CreateUserCommand): User {
        val newUser =
            User(
                username = command.username,
                firstName = command.firstName,
                lastName = command.lastName,
                email = command.email,
                phone = command.phone,
                birthday = command.birthday,
                lastSeen = LocalDateTime.now(),
            )
        return userRepository.save(newUser)
    }

    override fun getUserById(id: UUID): User? = userRepository.findById(id)

    override fun updateUser(
        id: UUID,
        command: UserUseCase.UpdateUserCommand,
    ): User {
        val user = userRepository.findById(id) ?: throw EntityNotFoundException("User with ID $id not found")

        val updatedUser =
            user.copy(
                firstName = command.firstName,
                lastName = command.lastName,
                phone = command.phone,
                lastSeen = command.lastSeen ?: user.lastSeen,
            )

        return userRepository.save(updatedUser)
    }

    override fun deleteUser(id: UUID) {
        val user = userRepository.findById(id) ?: throw EntityNotFoundException("User with ID $id not found")

        if (user.isActive()) {
            val softDeletedUser =
                user.copy(
                    deletedAt = LocalDateTime.now(),
                )
            userRepository.save(softDeletedUser)
        }
    }

    override fun getAllUsers(): List<User> = userRepository.findAll().filter { it.isActive() }
}
