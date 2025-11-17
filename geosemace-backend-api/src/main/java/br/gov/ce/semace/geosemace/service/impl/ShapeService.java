package br.gov.ce.semace.geosemace.service.impl;

import br.gov.ce.semace.geosemace.controller.dto.FiltroShapeDTO;
import br.gov.ce.semace.geosemace.controller.dto.ShapeDTO;
import br.gov.ce.semace.geosemace.controller.dto.ShapeResponseDTO;
import br.gov.ce.semace.geosemace.service.interfaces.IShapeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ShapeService implements IShapeService {

    private final WebClient webClient;

    @Value("${server.shape1.url}")
    private String shapeServer1Url;

    @Value("${server.shape2.url}")
    private String shapeServer2Url;

    @Override
    public ShapeResponseDTO getAllByFiltro(FiltroShapeDTO filtro) {
        StringBuilder mensagem = new StringBuilder();
        StringBuilder mensagemConexao = new StringBuilder();
        List<ShapeDTO> origem1 = new ArrayList<>();
        List<ShapeDTO> origem2 = new ArrayList<>();

        // 🔹 Origem 1
        try {
            List<ShapeDTO> r1 = webClient.post()
                    .uri(shapeServer1Url + "/api/shapes")
                    .bodyValue(filtro)
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<List<ShapeDTO>>() {})
                    .block();
            if (r1 != null) origem1.addAll(r1);
        } catch (Exception e) {
            mensagemConexao.append("Falha ao consultar servidor(es): ").append(shapeServer1Url);
        }

        // 🔹 Origem 2
        try {
            List<ShapeDTO> r2 = webClient.post()
                    .uri(shapeServer2Url + "/api/shapes")
                    .bodyValue(filtro)
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<List<ShapeDTO>>() {})
                    .block();
            if (r2 != null) origem2.addAll(r2);
        } catch (Exception e) {
            if (!mensagemConexao.isEmpty()) {
                mensagemConexao.append(", ").append(shapeServer2Url);
            }else {
                mensagemConexao.append("Falha ao consultar servidor(es): ").append(shapeServer2Url);
            }
        }

        // 🔹 Junta resultados
        List<ShapeDTO> todas = new ArrayList<>();
        todas.addAll(origem1);
        todas.addAll(origem2);

        // 🔹 Monta mensagem final
        if (todas.isEmpty()) {
            mensagem.append("Nenhum registro encontrado.");
        } else if (!todas.isEmpty()) {
            mensagem.append(todas.size()).append(" registro(s) encontrado(s)!");
        }

        return ShapeResponseDTO.builder()
                .mensagem(mensagem.toString())
                .mensagemConexao(mensagemConexao.toString())
                .dados(todas)
                .build();
    }



    @Override
    public ShapeResponseDTO getEntityById(Long id) {
        StringBuilder mensagem = new StringBuilder();
        StringBuilder mensagemConexao = new StringBuilder();
        ShapeDTO origem1 = null;
        ShapeDTO origem2 = null;

        // 🔹 Consulta origem 1
        try {
            origem1 = webClient.get()
                    .uri(shapeServer1Url + "/api/shapes/{id}", id)
                    .retrieve()
                    .bodyToMono(ShapeDTO.class)
                    .block();
        } catch (Exception e) {
            mensagemConexao.append("Falha ao consultar servidor ").append(shapeServer1Url);
        }

        // 🔹 Consulta origem 2
        try {
            origem2 = webClient.get()
                    .uri(shapeServer2Url + "/api/shapes/{id}", id)
                    .retrieve()
                    .bodyToMono(ShapeDTO.class)
                    .block();
        } catch (Exception e) {
            if (!mensagemConexao.isEmpty()) {
                mensagemConexao.append("\n ");
            }
            mensagemConexao.append("Falha ao consultar servidor ").append(shapeServer2Url);
        }

        // 🔹 Combina resultados
        List<ShapeDTO> todas = new ArrayList<>();
        if (origem1 != null) todas.add(origem1);
        if (origem2 != null) todas.add(origem2);

        // 🔹 Define mensagem final
        if (todas.isEmpty()) {
            mensagem.append("Nenhum registro encontrado.");
        } else if (!todas.isEmpty()) {
            mensagem.append(todas.size()).append(" registro(s) encontrado(s)!");
        }

        return new ShapeResponseDTO(mensagem.toString(),mensagemConexao.toString(), todas);
    }

}
