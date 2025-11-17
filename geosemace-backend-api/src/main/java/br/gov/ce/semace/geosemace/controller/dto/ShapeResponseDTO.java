package br.gov.ce.semace.geosemace.controller.dto;

import lombok.*;

import java.util.List;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShapeResponseDTO {
    private String mensagem;
    private String mensagemConexao;
    private List<ShapeDTO> dados;
}
