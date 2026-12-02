CREATE TABLE historico_reproducao (
    id BIGSERIAL PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    musica_id BIGINT NOT NULL,
    data_reproducao TIMESTAMP NOT NULL,
    concluida BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_historico_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id) ON DELETE CASCADE,
    CONSTRAINT fk_historico_musica FOREIGN KEY (musica_id) REFERENCES musica(id) ON DELETE CASCADE
);

CREATE INDEX idx_historico_usuario ON historico_reproducao(usuario_id);
CREATE INDEX idx_historico_data ON historico_reproducao(data_reproducao);
