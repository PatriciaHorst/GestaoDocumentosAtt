package br.com.gestao.demo.Entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "DOCUMENTO_TECNICO")
public class DocumentoTecnico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(name = "tipo", length = 30, nullable = false)
    private String tipo;

    @Column(name = "titulo", length = 150, nullable = false)
    private String titulo;

    @Column(name = "url_arquivo", length = 255, nullable = false)
    private String urlArquivo;

    @Column(name = "versao", length = 20, nullable = false)
    private String versao;
}
