package br.gov.ce.semace.geosemacepersist_api.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name="camada")
public class Camada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String url;
    @Column(name = "tipo_de_camada")
    private String tipoDeCamada;
    @Column(name = "nome_da_fonte")
    private String nomeDaFonte;
    @Column(name = "camada_geoserver")
    private String camadaGeoserver;
    @Column(name = "formato_padrao")
    private String formatoPadrao;
    @Column(columnDefinition = "TEXT")
    private String campos;
    private String filtros;
    private String version;
    private String service;
    @Column(name = "cor_camada")
    private String corCamada;
    private boolean ativo;
    @Column(name = "criado_em", updatable = false)
    private LocalDateTime criadoEm;
    @Column(name = "atualizado_em")
    private LocalDateTime atualizadoEm;

    @PrePersist
    public void onCreate() {
        LocalDateTime agora = LocalDateTime.now();
        this.criadoEm = agora;
        this.atualizadoEm = agora;
    }

    @PreUpdate
    public void onUpdate() {
        this.atualizadoEm = LocalDateTime.now();
    }
}
