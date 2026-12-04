package br.com.gestao.demo.DTO.DocumentoDto;

import br.com.gestao.demo.Entity.Produto;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DocumentoRequest(

        @NotNull(message = "O produto correspondente não pode estar nulo")
        Produto produto,

        @NotBlank(message = "O tipo do documento nao pode estar em branco")
        @Size(max = 30, message = "O tipo do documento pode ter no maximo 30 caracteres")
        String tipo,

        @NotBlank(message = "O titulo do documento não pode estar em branco")
        @Size(max = 150, message = "O titulo do documento pode ter no maximo 150 caracteres")
        String titulo,

        @NotBlank(message = "A url do arquivo do documento não pode estar em branco")
        @Size(max = 255, message = "A url do arquivo do documento pode ter no maximo 255 caracteres")
        String urlArquivo,

        @NotBlank(message = "A versao do documento não pode estar em branco")
        @Size(max = 20, message = "A versao do documento pode ter no maximo 20 caracteres")
        String versao
){}
