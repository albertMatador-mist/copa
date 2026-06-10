package com.copa.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class MaisEscaladasDTO {
    private String nomeSelecao;          // 1. nome da seleção
    private Long quantidadeTotalEscalada; // 2. quantidade total escalada
    private Double valorFinanceiroPartidas; // 3. valor total financeiro das partidas
}
