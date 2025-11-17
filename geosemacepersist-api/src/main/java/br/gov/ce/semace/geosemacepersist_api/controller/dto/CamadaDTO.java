package br.gov.ce.semace.geosemacepersist_api.controller.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CamadaDTO {
    private Long id;
    private String nome;
    private String url;
    private String tipoDeCamada;
    private String nomeDaFonte;
    private String camadaGeoserver;
    private String formatoPadrao;
    private String campos;
    private String filtros;
    private String version;
    private String service;
    private String corCamada;
    private boolean ativo;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;
}
