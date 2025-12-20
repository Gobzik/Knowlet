package com.knowlet.application.service

import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.stereotype.Service
import java.time.Duration

@Service
class TokenBlacklistService(
    private val redisTemplate: StringRedisTemplate,
) {
    private val blacklistKey = "blacklist:tokens"

    fun blacklistToken(
        token: String,
        expirationTimeMillis: Long,
    ) {
        val ttl = Duration.ofMillis(expirationTimeMillis - System.currentTimeMillis())
        redisTemplate.opsForValue().set("$blacklistKey:$token", "blacklisted", ttl)
    }

    fun isBlacklisted(token: String): Boolean = redisTemplate.hasKey("$blacklistKey:$token")
}
