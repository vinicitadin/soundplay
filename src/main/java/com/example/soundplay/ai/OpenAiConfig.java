package com.example.soundplay.ai;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração opcional do LangChain4j.
 * Ativada somente quando soundplay.ai.enabled=true.
 */
@Configuration
public class OpenAiConfig {

    @Bean
    @ConditionalOnProperty(name = "soundplay.ai.enabled", havingValue = "true")
    public ChatModel chatModel() {
        return OpenAiChatModel.builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .modelName("gpt-4o-mini")
                .build();
    }
}
