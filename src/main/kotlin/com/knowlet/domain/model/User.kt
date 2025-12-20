package com.knowlet.domain.model

import kotlin.jvm.JvmName
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.userdetails.UserDetails
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

data class User(
    @get:JvmName("getUsernameValue") val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val birthday: LocalDate,
    var lastSeen: LocalDateTime,
    val passwordHash: String? = null,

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
        return passwordHash
    }

    override fun getUsername(): String = username

    override fun isAccountNonExpired(): Boolean = true

    override fun isAccountNonLocked(): Boolean = true

    override fun isCredentialsNonExpired(): Boolean = true

    override fun isEnabled(): Boolean = true
}
