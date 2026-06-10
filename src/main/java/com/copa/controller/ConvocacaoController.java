package com.copa.controller;

import com.copa.model.Convocacao;
import com.copa.service.ConvocacaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/convocacoes")
@RequiredArgsConstructor
public class ConvocacaoController {

    private final ConvocacaoService convocacaoService;

    @PostMapping
    public ResponseEntity<Convocacao> registrar(@Valid @RequestBody Convocacao convocacao) {
        return ResponseEntity.status(201).body(convocacaoService.registrar(convocacao));
    }
}
