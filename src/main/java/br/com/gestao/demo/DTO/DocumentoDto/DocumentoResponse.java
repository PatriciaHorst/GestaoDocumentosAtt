package br.com.gestao.demo.DTO.DocumentoDto;

import br.com.gestao.demo.Entity.Produto;
import jakarta.validation.constraints.NotNull;

public record DocumentoResponse(

        Long id,

        Produto produto,

        String tipo,

        String titulo,

        String urlArquivo,

        String versao
) {
}
