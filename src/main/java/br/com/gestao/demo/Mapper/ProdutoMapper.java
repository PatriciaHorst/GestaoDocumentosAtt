package br.com.gestao.demo.Mapper;

import br.com.gestao.demo.DTO.ProdutoDto.ProdutoRequest;
import br.com.gestao.demo.DTO.ProdutoDto.ProdutoResponse;
import br.com.gestao.demo.Entity.Produto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ProdutoMapper {

    public Produto toEntity(ProdutoRequest request) {
        return Produto.builder()
                .numeroSerie(request.numeroSerie())
                .modelo(request.modelo())
                .linhaProducao(request.linhaProducao())
                .dataFabricacao(request.dataFabricacao()).build();
    }

    public ProdutoResponse toResponse(Produto produto){
        return new ProdutoResponse(
                produto.getId(),
                produto.getNumeroSerie(),
                produto.getModelo(),
                produto.getLinhaProducao(),
                produto.getDataFabricacao()
        );
    }

}
