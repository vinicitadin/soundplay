package com.example.soundplay.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "historico_reproducao")
public class HistoricoReproducao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "musica_id", nullable = false)
    private Musica musica;

    @Column(name = "data_reproducao", nullable = false)
    private LocalDateTime dataReproducao;

    @Column(nullable = false)
    private boolean concluida;

    public HistoricoReproducao() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Musica getMusica() { return musica; }
    public void setMusica(Musica musica) { this.musica = musica; }
    public LocalDateTime getDataReproducao() { return dataReproducao; }
    public void setDataReproducao(LocalDateTime dataReproducao) { this.dataReproducao = dataReproducao; }
    public boolean isConcluida() { return concluida; }
    public void setConcluida(boolean concluida) { this.concluida = concluida; }
}
