-- Script SQL: Sistema de Gestão da Copa do Mundo
-- Inserido via data.sql (executado automaticamente pelo Spring Boot ao iniciar)

-- Inserção de Seleções
INSERT INTO selecao (nome, grupo, fase, gols_marcados, gols_sofridos, valor_plantel, jogadores_disponiveis)
VALUES ('Brasil',    'A', 'Grupos', 0, 0, 250.5, 0);
INSERT INTO selecao (nome, grupo, fase, gols_marcados, gols_sofridos, valor_plantel, jogadores_disponiveis)
VALUES ('Argentina', 'B', 'Grupos', 0, 0, 210.0, 0);
INSERT INTO selecao (nome, grupo, fase, gols_marcados, gols_sofridos, valor_plantel, jogadores_disponiveis)
VALUES ('França',    'A', 'Grupos', 0, 0, 195.0, 0);

-- Inserção de Convocações
INSERT INTO convocacao (data_convocacao, quantidade, selecao_id) VALUES ('2026-05-01', 23, 1);
INSERT INTO convocacao (data_convocacao, quantidade, selecao_id) VALUES ('2026-05-03', 26, 2);
INSERT INTO convocacao (data_convocacao, quantidade, selecao_id) VALUES ('2026-05-05', 25, 3);

-- Atualiza jogadores_disponiveis após convocações
UPDATE selecao SET jogadores_disponiveis = 23 WHERE id = 1;
UPDATE selecao SET jogadores_disponiveis = 26 WHERE id = 2;
UPDATE selecao SET jogadores_disponiveis = 25 WHERE id = 3;

-- Inserção de Partidas
INSERT INTO partida (data_partida, quantidade, selecao_id) VALUES ('2026-06-10', 11, 1);
INSERT INTO partida (data_partida, quantidade, selecao_id) VALUES ('2026-06-11', 11, 2);
INSERT INTO partida (data_partida, quantidade, selecao_id) VALUES ('2026-06-12', 11, 3);

-- Atualiza jogadores_disponiveis após partidas
UPDATE selecao SET jogadores_disponiveis = 12 WHERE id = 1;
UPDATE selecao SET jogadores_disponiveis = 15 WHERE id = 2;
UPDATE selecao SET jogadores_disponiveis = 14 WHERE id = 3;
