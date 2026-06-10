package com.copa.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class LimiteDTO {
    private Long id;
    private String nomeSelecao;
    private String grupo;
    private Integer jogadoresDisponiveis;
    private String tipoLimite;       // "MINIMO" ou "MAXIMO"
    private Double percentualNivel;  // percentual em relação ao limite atingido
}
