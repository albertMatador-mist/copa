package com.copa.repository;

import com.copa.model.Convocacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface ConvocacaoRepository extends JpaRepository<Convocacao, Long> {

    List<Convocacao> findByDataConvocacaoBetween(LocalDate dataInicial, LocalDate dataFinal);

    @Query("SELECT c FROM Convocacao c WHERE c.selecao.id = :selecaoId " +
           "AND c.dataConvocacao BETWEEN :dataInicial AND :dataFinal")
    List<Convocacao> findBySelecaoAndPeriodo(
            @Param("selecaoId") Long selecaoId,
            @Param("dataInicial") LocalDate dataInicial,
            @Param("dataFinal") LocalDate dataFinal);
}
