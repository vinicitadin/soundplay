package com.example.soundplay.controller;

import com.example.soundplay.service.ProximaMusicaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reproducao")
public class ReproducaoController {

    private final ProximaMusicaService proximaMusicaService;

    public ReproducaoController(ProximaMusicaService proximaMusicaService) {
        this.proximaMusicaService = proximaMusicaService;
    }

    @GetMapping("/proxima")
    public ResponseEntity<String> proxima(@RequestParam String historico,
                                         @RequestParam String musicaAtual) {
        return ResponseEntity.ok(proximaMusicaService.sugerirProximaMusica(historico, musicaAtual));
    }
}
