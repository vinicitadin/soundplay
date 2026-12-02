package com.example.soundplay.service;

import com.example.soundplay.ai.SoundplayAIAssistant;
import org.springframework.stereotype.Service;

@Service
public class PlaylistAutomaticaService {

    private final SoundplayAIAssistant iaAssistant;

    public PlaylistAutomaticaService(SoundplayAIAssistant iaAssistant) {
        this.iaAssistant = iaAssistant;
    }

    public String gerarPlaylist(String estilo, String contexto) {
        return iaAssistant.gerarPlaylist(estilo, contexto);
    }
}
