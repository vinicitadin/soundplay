package com.example.soundplay.service;

import com.example.soundplay.ai.SoundplayAIAssistant;
import org.springframework.stereotype.Service;

@Service
public class ProximaMusicaService {

    private final SoundplayAIAssistant iaAssistant;

    public ProximaMusicaService(SoundplayAIAssistant iaAssistant) {
        this.iaAssistant = iaAssistant;
    }

    public String sugerirProximaMusica(String historico, String musicaAtual) {
        return iaAssistant.sugerirProximaMusica(historico, musicaAtual);
    }
}
