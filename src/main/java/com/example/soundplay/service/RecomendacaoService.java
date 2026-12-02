package com.example.soundplay.service;

import com.example.soundplay.ai.SoundplayAIAssistant;
import org.springframework.stereotype.Service;

@Service
public class RecomendacaoService {

    private final SoundplayAIAssistant iaAssistant;

    public RecomendacaoService(SoundplayAIAssistant iaAssistant) {
        this.iaAssistant = iaAssistant;
    }

    public String recomendarParaUsuario(String perfilUsuario) {
        return iaAssistant.recomendarMusicas(perfilUsuario);
    }
}
