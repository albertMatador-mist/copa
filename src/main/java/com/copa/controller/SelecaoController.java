package com.copa.controller;

import com.copa.dto.GrupoPlantelDTO;
import com.copa.dto.LimiteDTO;
import com.copa.model.Selecao;
import com.copa.repository.SelecaoRepository;
import com.copa.service.RelatorioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/selecoes")
@RequiredArgsConstructor
public class SelecaoController {

    private final SelecaoRepository selecaoRepository;
    private final RelatorioService relatorioService;

    @GetMapping
    public List<Selecao> listar() {
        return selecaoRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Selecao> cadastrar(@Valid @RequestBody Selecao selecao) {
        return ResponseEntity.status(201).body(selecaoRepository.save(selecao));
    }

    @GetMapping("/grupo")
    public List<GrupoPlantelDTO> listarPorGrupo() {
        return relatorioService.listarPorGrupo();
    }

    @GetMapping("/limites")
    public List<LimiteDTO> listarNosLimites() {
        return relatorioService.listarNosLimites();
    }
}
