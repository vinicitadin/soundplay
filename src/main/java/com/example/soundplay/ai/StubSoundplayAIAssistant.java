package com.example.soundplay.ai;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Component;

/**
 * Assistente de fallback usado enquanto não existe uma chave/API real.
 */
@Component
@ConditionalOnMissingBean(SoundplayAIAssistant.class)
public class StubSoundplayAIAssistant implements SoundplayAIAssistant {

    @Override
    public String recomendarMusicas(String perfilUsuario) {
        return "Estrutura de recomendação pronta. Configure OPENAI_API_KEY e soundplay.ai.enabled=true.";
    }

    @Override
    public String gerarPlaylist(String estilo, String contexto) {
        return "Estrutura de playlist pronta para estilo='" + estilo + "' e contexto='" + contexto + "'.";
    }

    @Override
    public String sugerirProximaMusica(String historico, String musicaAtual) {
        return "Estrutura de reprodução pronta. Música atual='" + musicaAtual + "'.";
    }
}
