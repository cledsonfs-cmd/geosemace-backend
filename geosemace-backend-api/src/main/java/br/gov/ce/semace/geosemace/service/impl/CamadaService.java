package br.gov.ce.semace.geosemace.service.impl;


import br.gov.ce.semace.geosemace.controller.dto.CamadaDTO;
import br.gov.ce.semace.geosemace.service.interfaces.ICamadaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CamadaService implements ICamadaService {

    private final WebClient webClient;
    @Value("${server.camada.url}")
    private String camadaServerUrl;

    @Override
    public List<CamadaDTO> getEntities(CamadaDTO filtro) {
        var retorno =  webClient.get()
                .uri(camadaServerUrl+"/api/camadas")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<CamadaDTO>>() {})
                .block();
        return retorno;
    }

    @Override
    public List<CamadaDTO> getAll() {
        var retorno =  webClient.get()
                .uri(camadaServerUrl+"/api/camadas")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<CamadaDTO>>() {})
                .block();
        return retorno;
    }

    @Override
    public List<CamadaDTO> getAtivas() {
        var retorno =  webClient.get()
                .uri(camadaServerUrl+"/api/camadas/ativas")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<CamadaDTO>>() {})
                .block();
        return retorno;
    }

    @Override
    public CamadaDTO getEntityById(Long id) {
        return webClient.get()
                .uri(camadaServerUrl+"/api/camadas/" + id)
                .retrieve()
                .bodyToMono(CamadaDTO.class)
                .block();
    }

    @Override
    public CamadaDTO save(CamadaDTO objeto) {
        return webClient.post()
                .uri(camadaServerUrl+"/api/camadas")
                .bodyValue(objeto)
                .retrieve()
                .bodyToMono(CamadaDTO.class)
                .block();
    }

    @Override
    public CamadaDTO update(CamadaDTO objeto) {
        return webClient.put()
                .uri(camadaServerUrl+"/api/camadas")
                .bodyValue(objeto)
                .retrieve()
                .bodyToMono(CamadaDTO.class)
                .block();
    }

    @Override
    public void delete(Long id) {
        webClient.delete()
                .uri(camadaServerUrl+"/api/camadas/" + id)
                .retrieve()
                .bodyToMono(CamadaDTO.class)
                .block();
    }

    @Override
    public Map<String, Integer> getTotais() {
        Map<String, Integer> totais = new HashMap<>();
        List<String> tipos = new ArrayList<>();
        List<String> fontes = new ArrayList<>();

        List<CamadaDTO> camadas =  getAll();

        for(CamadaDTO camada : camadas){
            if(!tipos.contains(camada.getTipoDeCamada())){
                tipos.add(camada.getTipoDeCamada());
            }

            if(!fontes.contains(camada.getNomeDaFonte())){
                fontes.add(camada.getNomeDaFonte());
            }
        }

        totais.put("tipos", tipos.size());
        totais.put("fontes", fontes.size());

        return totais;
    }



}
