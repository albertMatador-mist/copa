package com.copa.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class GrupoPlantelDTO {
    private String grupo;
    private Long totalJogadoresConvocados;
    private Double valorTotalPlantel;
}
