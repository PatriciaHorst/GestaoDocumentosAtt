package br.com.gestao.demo.DTO.ProdutoDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ProdutoRequest(


        @NotBlank(message = "O numero de série não pode estar em branco")
        @Size(max = 50, message = "O numero de serie so pode ter ate 50 caracteres")
        String numeroSerie,

        @NotBlank(message = "O modelo não pode estar em branco")
        @Size(max = 100, message = "O modelo so pode ter ate 100 caracteres")
        String modelo,

        @NotBlank(message = "A linha de produção não pode estra em branco")
        @Size(max = 100, message = "A linha de produção so pode ter ate 100 caracteres")
        String linhaProducao,

        @NotNull(message = "A data de fabricação não pode estar nula")
        LocalDate dataFabricacao
) {}
