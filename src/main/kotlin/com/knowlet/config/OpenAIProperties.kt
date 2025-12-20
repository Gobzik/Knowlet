package com.knowlet.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "application.openai")
data class OpenAIProperties(
    var apiKey: String = "",
    var model: String = "gpt-5-mini",
)
