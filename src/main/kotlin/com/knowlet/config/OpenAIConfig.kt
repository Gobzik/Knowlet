package com.knowlet.config

import com.aallam.openai.api.http.Timeout
import com.aallam.openai.client.OpenAI
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import kotlin.time.Duration.Companion.seconds

@Configuration
class OpenAIConfig(
    private val openAIProperties: OpenAIProperties,
) {
    @Bean
    fun openAIClient(): OpenAI =
        OpenAI(
            token = openAIProperties.apiKey,
            timeout = Timeout(socket = 60.seconds),
        )
}
