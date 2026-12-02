package com.example.soundplay.repository;

import com.example.soundplay.entity.HistoricoReproducao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoricoReproducaoRepository
        extends JpaRepository<HistoricoReproducao, Long> {

    List<HistoricoReproducao> findByUsuarioIdOrderByDataReproducaoDesc(Long usuarioId);
}
