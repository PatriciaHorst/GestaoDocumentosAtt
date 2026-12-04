package br.com.gestao.demo.Mapper;

import br.com.gestao.demo.DTO.CertificadoDto.CertificadoRequest;
import br.com.gestao.demo.DTO.CertificadoDto.CertificadoResponse;
import br.com.gestao.demo.Entity.Certificado;

public class CertificadoMapper {

    public Certificado toEntity(CertificadoRequest request) {
        return Certificado.builder()
                .produto(request.produto())
                .numeroEmissao(request.numeroEmissao())
                .orgaoEmissor(request.orgaoEmissor())
                .dataEmissao(request.dataEmissao())
                .dataValidade(request.dataValidade()).build();

    }

    public CertificadoResponse toResponse(Certificado certificado) {
        return new CertificadoResponse(
                certificado.getId(),
                certificado.getProduto(),
                certificado.getNumeroEmissao(),
                certificado.getOrgaoEmissor(),
                certificado.getDataEmissao(),
                certificado.getDataValidade()
        );
    }
}
