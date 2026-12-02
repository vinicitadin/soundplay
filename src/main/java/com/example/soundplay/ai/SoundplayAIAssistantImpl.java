package com.example.soundplay.ai;

import dev.langchain4j.model.chat.ChatModel;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Component;

/**
 * Implementação básica e desacoplada do assistente de IA.
 * LangChain4j só é chamado quando ChatModel estiver disponível.
 */
@Component
@ConditionalOnBean(ChatModel.class)
public class SoundplayAIAssistantImpl implements SoundplayAIAssistant {

    private final ChatModel chatModel;

    public SoundplayAIAssistantImpl(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @Override
    public String recomendarMusicas(String perfilUsuario) {
        return chatModel.chat(
                "Com base no perfil musical do usuário abaixo, sugira 5 músicas compatíveis e explique por quê: "
                        + perfilUsuario);
    }

    @Override
    public String gerarPlaylist(String estilo, String contexto) {
        return chatModel.chat(
                "Crie uma playlist para o estilo '" + estilo + "' com foco em '" + contexto + "'. "
                        + "Responda em formato JSON com uma lista de músicas.");
    }

    @Override
    public String sugerirProximaMusica(String historico, String musicaAtual) {
        return chatModel.chat(
                "Com base no histórico de reprodução e na música atual, sugira a melhor próxima música. "
                        + "Histórico: " + historico + ". Música atual: " + musicaAtual);
    }
}
