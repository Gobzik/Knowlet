package com.knowlet.common.util

import java.util.*

/**
 * Utility for generating unique IDs
 */
object IdGenerator {
    fun generateId(): String = UUID.randomUUID().toString()
    fun generateUUID(): UUID = UUID.randomUUID()
}
