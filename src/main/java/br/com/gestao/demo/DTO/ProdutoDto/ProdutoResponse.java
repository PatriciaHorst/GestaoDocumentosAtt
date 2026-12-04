package br.com.gestao.demo.DTO.ProdutoDto;

import java.time.LocalDate;

public record ProdutoResponse(

        Long id,

        String numeroSerie,

        String modelo,

        String linhaProducao,

        LocalDate dataFabricacao
) {}
