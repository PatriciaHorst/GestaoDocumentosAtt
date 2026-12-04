package br.com.gestao.demo.DTO.CertificadoDto;

import br.com.gestao.demo.Entity.Produto;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CertificadoRequest(

    @NotBlank(message = "O produto do certificado não pode estar em branco")
    Produto produto,

    @NotNull(message = "O numero de emissao do certificado não pode estar nulo")
    Long numeroEmissao,

    @NotBlank(message = "O orgão emissor do certificado não pode estar em branco")
    @Size(max = 150, message = "O orgão emissor do documenyto pode ter no maximo 150 caracteres")
    String orgaoEmissor,

    @NotNull(message ="A data de emissao do certificado não pode estar nulo")
    LocalDate dataEmissao,

    @NotNull(message ="A data de validade do certificado não pode estar nulo")
    LocalDate dataValidade

) {
}
