package com.example.soundplay.controller;

import com.example.soundplay.service.PlaylistAutomaticaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/playlists")
public class PlaylistIAController {

    private final PlaylistAutomaticaService playlistAutomaticaService;

    public PlaylistIAController(PlaylistAutomaticaService playlistAutomaticaService) {
        this.playlistAutomaticaService = playlistAutomaticaService;
    }

    @GetMapping("/automatica")
    public ResponseEntity<String> gerar(@RequestParam String estilo,
                                       @RequestParam String contexto) {
        return ResponseEntity.ok(playlistAutomaticaService.gerarPlaylist(estilo, contexto));
    }
}
