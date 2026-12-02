package com.example.soundplay.ai;

/**
 * Contrato preparado para integrar um provedor de IA no futuro.
 * A implementação pode usar LangChain4j ou outro cliente de forma isolada.
 */
public interface SoundplayAIAssistant {

    String recomendarMusicas(String perfilUsuario);

    String gerarPlaylist(String estilo, String contexto);

    String sugerirProximaMusica(String historico, String musicaAtual);
}
