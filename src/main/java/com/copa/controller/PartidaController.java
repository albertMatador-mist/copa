package com.copa.controller;

import com.copa.dto.HistoricoDTO;
import com.copa.dto.MaisEscaladasDTO;
import com.copa.model.Partida;
import com.copa.repository.PartidaRepository;
import com.copa.service.PartidaService;
import com.copa.service.RelatorioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/partidas")
@RequiredArgsConstructor
public class PartidaController {

    private final PartidaService partidaService;
    private final PartidaRepository partidaRepository;
    private final RelatorioService relatorioService;

    @GetMapping
    public List<Partida> listar() {
        return partidaRepository.findAllByOrderByDataPartidaDesc();
    }

    @PostMapping
    public ResponseEntity<Partida> registrar(@Valid @RequestBody Partida partida) {
        return ResponseEntity.status(201).body(partidaService.registrar(partida));
    }

    @GetMapping("/historico")
    public List<HistoricoDTO> historico(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFinal) {
        return relatorioService.historicoPorPeriodo(dataInicial, dataFinal);
    }

    @GetMapping("/mais-escaladas")
    public List<MaisEscaladasDTO> maisEscaladas(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFinal) {
        return relatorioService.maisEscaladasNoPeriodo(dataInicial, dataFinal);
    }
}
