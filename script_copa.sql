-- ============================================================
-- SCRIPT SQL — Sistema de Gestão da Copa do Mundo
-- Banco: H2 (compatível com MySQL/PostgreSQL com ajustes mínimos)
-- ============================================================

-- Criação das Tabelas

CREATE TABLE IF NOT EXISTS selecao (
    id                      BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome                    VARCHAR(100) NOT NULL,
    grupo                   VARCHAR(10)  NOT NULL,
    fase                    VARCHAR(50),
    gols_marcados           INT          DEFAULT 0,
    gols_sofridos           INT          DEFAULT 0,
    valor_plantel           DECIMAL(10,2) NOT NULL,
    jogadores_disponiveis   INT          DEFAULT 0
);

CREATE TABLE IF NOT EXISTS convocacao (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    data_convocacao     DATE NOT NULL,
    quantidade          INT  NOT NULL,
    selecao_id          BIGINT NOT NULL,
    CONSTRAINT fk_convocacao_selecao FOREIGN KEY (selecao_id) REFERENCES selecao(id)
);

CREATE TABLE IF NOT EXISTS partida (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    data_partida    DATE NOT NULL,
    quantidade      INT  NOT NULL,
    selecao_id      BIGINT NOT NULL,
    CONSTRAINT fk_partida_selecao FOREIGN KEY (selecao_id) REFERENCES selecao(id)
);

-- ============================================================
-- View vw_copa: saldo de gols e valor total do plantel por seleção
-- ============================================================

CREATE VIEW IF NOT EXISTS vw_copa AS
SELECT
    s.id,
    s.nome                          AS nome_selecao,
    s.grupo,
    s.fase,
    s.gols_marcados,
    s.gols_sofridos,
    (s.gols_marcados - s.gols_sofridos) AS saldo_gols,
    s.valor_plantel                 AS valor_plantel_milhoes,
    s.jogadores_disponiveis
FROM selecao s;

-- ============================================================
-- Dados de exemplo (mínimo 3 registros em cada tabela)
-- ============================================================

INSERT INTO selecao (nome, grupo, fase, gols_marcados, gols_sofridos, valor_plantel, jogadores_disponiveis)
VALUES ('Brasil',    'A', 'Grupos', 3, 1, 250.5, 12);

INSERT INTO selecao (nome, grupo, fase, gols_marcados, gols_sofridos, valor_plantel, jogadores_disponiveis)
VALUES ('Argentina', 'B', 'Grupos', 2, 0, 210.0, 15);

INSERT INTO selecao (nome, grupo, fase, gols_marcados, gols_sofridos, valor_plantel, jogadores_disponiveis)
VALUES ('França',    'A', 'Grupos', 1, 1, 195.0, 14);

INSERT INTO convocacao (data_convocacao, quantidade, selecao_id) VALUES ('2026-05-01', 23, 1);
INSERT INTO convocacao (data_convocacao, quantidade, selecao_id) VALUES ('2026-05-03', 26, 2);
INSERT INTO convocacao (data_convocacao, quantidade, selecao_id) VALUES ('2026-05-05', 25, 3);

INSERT INTO partida (data_partida, quantidade, selecao_id) VALUES ('2026-06-10', 11, 1);
INSERT INTO partida (data_partida, quantidade, selecao_id) VALUES ('2026-06-11', 11, 2);
INSERT INTO partida (data_partida, quantidade, selecao_id) VALUES ('2026-06-12', 11, 3);

-- ============================================================
-- Consulta de verificação da view
-- ============================================================
-- SELECT * FROM vw_copa;
