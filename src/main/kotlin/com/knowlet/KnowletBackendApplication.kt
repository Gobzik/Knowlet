package com.knowlet

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KnowletBackendApplication

fun main(args: Array<String>) {
    runApplication<KnowletBackendApplication>(*args)
}
