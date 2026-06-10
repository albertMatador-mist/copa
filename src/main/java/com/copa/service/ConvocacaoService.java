package com.copa.service;

import com.copa.model.Convocacao;
import com.copa.model.Selecao;
import com.copa.repository.ConvocacaoRepository;
import com.copa.repository.SelecaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConvocacaoService {

    private final ConvocacaoRepository convocacaoRepository;
    private final SelecaoRepository selecaoRepository;

    public Convocacao registrar(Convocacao convocacao) {
        Selecao selecao = selecaoRepository.findById(convocacao.getSelecao().getId())
                .orElseThrow(() -> new RuntimeException("Seleção não encontrada"));

        selecao.setJogadoresDisponiveis(selecao.getJogadoresDisponiveis() + convocacao.getQuantidade());
        selecaoRepository.save(selecao);

        convocacao.setSelecao(selecao);
        return convocacaoRepository.save(convocacao);
    }
}
