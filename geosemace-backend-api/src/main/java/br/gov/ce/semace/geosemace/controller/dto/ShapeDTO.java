package br.gov.ce.semace.geosemace.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@AllArgsConstructor
@Data
public class ShapeDTO {

    //fiscalização / licenciamento
    private Long id;
    private String tipo; //fiscalização ou licenciamento
    private String spu;
    private String doc;
    private String cnpjcpf;
    private String municipio;
    private String geojson;

    //fiscalização
    private String fiscalizacaoTipoDoc;
    private String fiscalizacaoAutuado; //fiscalização

    //licenciamento
    private String nome;
    private String tipoZona;
    private String tipoProcesso;
    private String atividade;
    private String situacao;
    private LocalDate dataEmissao;
    private LocalDate dataAberturaProcesso;

}
