package com.example.soundplay.service;

import com.example.soundplay.entity.HistoricoReproducao;
import com.example.soundplay.repository.HistoricoReproducaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoricoReproducaoService {

    private final HistoricoReproducaoRepository repository;

    public HistoricoReproducaoService(HistoricoReproducaoRepository repository) {
        this.repository = repository;
    }

    public List<HistoricoReproducao> buscarPorUsuario(Long usuarioId) {
        return repository.findByUsuarioIdOrderByDataReproducaoDesc(usuarioId);
    }

    public HistoricoReproducao registrar(HistoricoReproducao historico) {
        return repository.save(historico);
    }
}
