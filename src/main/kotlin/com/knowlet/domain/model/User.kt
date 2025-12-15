package com.knowlet.domain.model

import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.userdetails.UserDetails
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*


data class User(
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val birthday: LocalDate,
    var lastSeen: LocalDateTime,
    val passwordHash: String,

    override val id: UUID = UUID.randomUUID(),
    override val createdAt: LocalDateTime = LocalDateTime.now(),
    override var deletedAt: LocalDateTime? = null

) : BaseEntity(id, createdAt, deletedAt), UserDetails {
    override fun getAuthorities(): MutableCollection<out GrantedAuthority> {
        // For simplicity, we return an empty list. In a real app, this would
        // return roles/permissions.
        return mutableListOf()
    }

    override fun getPassword(): String? {
        // The password is not stored in the domain model.
        // This method is typically used by the AuthenticationProvider.
        // We rely on the persistence layer to provide the password hash
        // to the DaoAuthenticationProvider.
        return null
    }

}
