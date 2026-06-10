package com.copa.service;

import com.copa.dto.*;
import com.copa.model.Convocacao;
import com.copa.model.Partida;
import com.copa.model.Selecao;
import com.copa.repository.ConvocacaoRepository;
import com.copa.repository.PartidaRepository;
import com.copa.repository.SelecaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RelatorioService {

    private final SelecaoRepository selecaoRepository;
    private final ConvocacaoRepository convocacaoRepository;
    private final PartidaRepository partidaRepository;

    public List<GrupoPlantelDTO> listarPorGrupo() {
        List<Selecao> selecoes = selecaoRepository.findAllOrderByGrupo();
        List<Convocacao> todasConvocacoes = convocacaoRepository.findAll();

        Map<String, List<Selecao>> porGrupo = selecoes.stream()
                .collect(Collectors.groupingBy(Selecao::getGrupo));

        List<GrupoPlantelDTO> resultado = new ArrayList<>();

        for (Map.Entry<String, List<Selecao>> entry : new TreeMap<>(porGrupo).entrySet()) {
            String grupo = entry.getKey();
            List<Selecao> selecoesDoGrupo = entry.getValue();

            long totalConvocados = todasConvocacoes.stream()
                    .filter(c -> c.getSelecao() != null &&
                            grupo.equals(c.getSelecao().getGrupo()))
                    .mapToLong(Convocacao::getQuantidade)
                    .sum();

            double valorTotal = selecoesDoGrupo.stream()
                    .mapToDouble(s -> s.getValorPlantel() != null ? s.getValorPlantel() : 0.0)
                    .sum();

            resultado.add(new GrupoPlantelDTO(grupo, totalConvocados, valorTotal));
        }

        return resultado;
    }

    public List<HistoricoDTO> historicoPorPeriodo(LocalDate dataInicial, LocalDate dataFinal) {
        List<Selecao> selecoes = selecaoRepository.findAll();
        List<HistoricoDTO> resultado = new ArrayList<>();

        for (Selecao selecao : selecoes) {
            List<Convocacao> convocacoes = convocacaoRepository
                    .findByDataConvocacaoBetween(dataInicial, dataFinal)
                    .stream()
                    .filter(c -> c.getSelecao() != null && c.getSelecao().getId().equals(selecao.getId()))
                    .collect(Collectors.toList());

            List<Partida> partidas = partidaRepository
                    .findByDataPartidaBetweenOrderByDataPartidaAsc(dataInicial, dataFinal)
                    .stream()
                    .filter(p -> p.getSelecao() != null && p.getSelecao().getId().equals(selecao.getId()))
                    .collect(Collectors.toList());

            long totalConvocacoes = convocacoes.stream().mapToLong(Convocacao::getQuantidade).sum();
            long totalPartidas = partidas.stream().mapToLong(Partida::getQuantidade).sum();
            long saldo = totalConvocacoes - totalPartidas;

            double valorFinanceiroConvocacoes = convocacoes.stream()
                    .mapToDouble(c -> c.getQuantidade() * (selecao.getValorPlantel() / 100.0))
                    .sum();

            double valorFinanceiroPartidas = partidas.stream()
                    .mapToDouble(p -> p.getQuantidade() * (selecao.getValorPlantel() / 100.0))
                    .sum();

            if (totalConvocacoes > 0 || totalPartidas > 0) {
                resultado.add(new HistoricoDTO(
                        selecao.getNome(),
                        selecao.getGrupo(),
                        totalConvocacoes,
                        totalPartidas,
                        saldo,
                        valorFinanceiroConvocacoes,
                        valorFinanceiroPartidas
                ));
            }
        }

        return resultado;
    }

    public List<MaisEscaladasDTO> maisEscaladasNoPeriodo(LocalDate dataInicial, LocalDate dataFinal) {
        List<Partida> partidas = partidaRepository
                .findMaisEscaladasNoPeriodo(dataInicial, dataFinal);

        Map<Long, List<Partida>> porSelecao = partidas.stream()
                .filter(p -> p.getSelecao() != null)
                .collect(Collectors.groupingBy(p -> p.getSelecao().getId()));

        List<MaisEscaladasDTO> resultado = new ArrayList<>();

        for (Map.Entry<Long, List<Partida>> entry : porSelecao.entrySet()) {
            List<Partida> partidasSelecao = entry.getValue();
            Selecao selecao = partidasSelecao.get(0).getSelecao();

            long totalEscalados = partidasSelecao.stream()
                    .mapToLong(Partida::getQuantidade).sum();

            double valorFinanceiro = partidasSelecao.stream()
                    .mapToDouble(p -> p.getQuantidade() * (selecao.getValorPlantel() / 100.0))
                    .sum();

            resultado.add(new MaisEscaladasDTO(selecao.getNome(), totalEscalados, valorFinanceiro));
        }

        resultado.sort(Comparator.comparingLong(MaisEscaladasDTO::getQuantidadeTotalEscalada).reversed());

        return resultado;
    }

    public List<LimiteDTO> listarNosLimites() {
        List<Selecao> selecoes = selecaoRepository.findAll();
        List<Convocacao> todasConvocacoes = convocacaoRepository.findAll();
        List<LimiteDTO> resultado = new ArrayList<>();

        for (Selecao selecao : selecoes) {
            long totalConvocado = todasConvocacoes.stream()
                    .filter(c -> c.getSelecao() != null && c.getSelecao().getId().equals(selecao.getId()))
                    .mapToLong(Convocacao::getQuantidade)
                    .sum();

            if (selecao.getJogadoresDisponiveis() != null && selecao.getJogadoresDisponiveis() <= 0) {
                double percentual = 0.0; // 0% de disponibilidade
                resultado.add(new LimiteDTO(
                        selecao.getId(),
                        selecao.getNome(),
                        selecao.getGrupo(),
                        selecao.getJogadoresDisponiveis(),
                        "MINIMO",
                        percentual
                ));
            }

            if (totalConvocado >= 100) {
                double percentual = Math.min((totalConvocado / 100.0) * 100.0, 100.0);
                resultado.add(new LimiteDTO(
                        selecao.getId(),
                        selecao.getNome(),
                        selecao.getGrupo(),
                        selecao.getJogadoresDisponiveis(),
                        "MAXIMO",
                        percentual
                ));
            }
        }

        return resultado;
    }
}
