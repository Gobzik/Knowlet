package com.knowlet.common.util

import java.util.UUID

object IdGenerator {
    fun generateId(): String = UUID.randomUUID().toString()

    fun generateUUID(): UUID = UUID.randomUUID()
}
