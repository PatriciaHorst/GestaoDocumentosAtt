package br.com.gestao.demo.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CollectionIdMutability;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "PRODUTO")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_serie", length = 50, nullable = false)
    private String numeroSerie;

    @Column(name = "modelo", length = 100, nullable = false)
    private String modelo;

    @Column(name = "linha_producao", length = 100, nullable = false)
    private String linhaProducao;

    @Column(name = "data_fabricacao", nullable = false)
    private LocalDate dataFabricacao;

    @OneToMany(mappedBy = "produto")
    private List<DocumentoTecnico> documentos = new ArrayList<>();

    @OneToMany(mappedBy = "produto")
    private List<Certificado> certificados = new ArrayList<>();

}
