package com.copa.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class HistoricoDTO {
    private String nomeSelecao;       // 1. nome da seleção
    private String grupo;             // 2. grupo
    private Long totalConvocacoes;    // 3. total de convocações (quantidade somada)
    private Long totalPartidas;       // 4. total de partidas (quantidade somada)
    private Long saldoPeriodo;        // 5. saldo no período (conv - partidas)
    private Double valorFinanceiroConvocacoes; // 6. valor total financeiro das convocações
    private Double valorFinanceiroPartidas;    // 7. valor total financeiro das partidas
}
