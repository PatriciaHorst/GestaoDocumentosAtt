package br.com.gestao.demo.DTO.CertificadoDto;

import br.com.gestao.demo.Entity.Produto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CertificadoResponse(

         Long id,

         Produto produto,

         Long numeroEmissao,

         String orgaoEmissor,

         LocalDate dataEmissao,

         LocalDate dataValidade
) {
}
