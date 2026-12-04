package br.com.gestao.demo.Mapper;

import br.com.gestao.demo.DTO.DocumentoDto.DocumentoRequest;
import br.com.gestao.demo.DTO.DocumentoDto.DocumentoResponse;
import br.com.gestao.demo.Entity.DocumentoTecnico;
import br.com.gestao.demo.Entity.Produto;
import org.springframework.stereotype.Component;

import javax.print.Doc;

@Component
public class DocumentoMapper {

    public DocumentoTecnico toEntity(DocumentoRequest request){
        return DocumentoTecnico.builder()
                .produto(request.produto())
                .tipo(request.tipo())
                .titulo(request.titulo())
                .urlArquivo(request.urlArquivo())
                .versao(request.versao()).build();
    }

   public DocumentoResponse toResponse(DocumentoTecnico documento){
      return new DocumentoResponse(
              documento.getId(),
              documento.getProduto(),
              documento.getTipo(),
              documento.getTitulo(),
              documento.getUrlArquivo(),
              documento.getVersao()
       );
   }
}
