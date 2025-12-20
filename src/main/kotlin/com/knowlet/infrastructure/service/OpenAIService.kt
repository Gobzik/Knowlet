package com.knowlet.infrastructure.service

import com.aallam.openai.api.chat.ChatCompletion
import com.aallam.openai.api.chat.ChatCompletionRequest
import com.aallam.openai.api.chat.ChatMessage
import com.aallam.openai.api.chat.ChatRole
import com.aallam.openai.api.model.ModelId
import com.aallam.openai.client.OpenAI
import com.knowlet.config.OpenAIProperties
import kotlinx.coroutines.runBlocking
import org.springframework.stereotype.Service

@Service
class OpenAIService(
    private val openAIClient: OpenAI,
    private val openAIProperties: OpenAIProperties,
) {
    fun generateDemo(prompt: String): String {
        val fullPrompt =
            """
            Создай интерактивную МОБИЛЬНУЮ (формат экрана 9:16) демку по теме: $prompt 
            КАЧЕСТВЕННЫЙ и красивый дизайн. 
            Элементы адаптивные, КОРРЕКТНО на экране 9:16
            Отдай ТОЛЬКО HTML-файл(CSS+JS внутри)
            """.trimIndent()

        return runBlocking {
            val chatCompletionRequest =
                ChatCompletionRequest(
                    model = ModelId(openAIProperties.model),
                    messages =
                        listOf(
                            ChatMessage(
                                role = ChatRole.User,
                                content = fullPrompt,
                            ),
                        ),
                )

            val completion: ChatCompletion = openAIClient.chatCompletion(chatCompletionRequest)
            val rawHtml = completion.choices.firstOrNull()?.message?.content ?: ""

            editCode(rawHtml)
        }
    }

    private fun editCode(rawCode: String): String {
        val startTag = "<html>"
        val endTag = "</html>"
        val start = rawCode.indexOf(startTag)
        val end = rawCode.indexOf(endTag)

        return if (start != -1 && end != -1) {
            rawCode.substring(start, end + endTag.length)
        } else {
            rawCode
        }
    }
}
