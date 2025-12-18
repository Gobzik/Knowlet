package com.knowlet.application.service

import org.springframework.stereotype.Service
import java.util.concurrent.ConcurrentHashMap


@Service
class TokenBlacklistService {
    // Key: Token string, Value: Expiration timestamp (Long)
    private val blacklist: ConcurrentHashMap<String, Long> = ConcurrentHashMap()

    fun blacklistToken(token: String, expirationTimeMillis: Long) {
        blacklist[token] = expirationTimeMillis
    }

    fun isBlacklisted(token: String): Boolean {
        blacklist.forEach { (key, value) ->
            if (value < System.currentTimeMillis()) {
                blacklist.remove(key)
            }
        }
        return blacklist.containsKey(token)
    }
}
