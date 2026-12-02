package com.example.soundplay.controller;

import com.example.soundplay.service.RecomendacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/recomendacoes")
public class RecomendacaoController {

    private final RecomendacaoService recomendacaoService;

    public RecomendacaoController(RecomendacaoService recomendacaoService) {
        this.recomendacaoService = recomendacaoService;
    }

    @GetMapping
    public ResponseEntity<String> recomendar(@RequestParam String perfilUsuario) {
        return ResponseEntity.ok(recomendacaoService.recomendarParaUsuario(perfilUsuario));
    }
}
