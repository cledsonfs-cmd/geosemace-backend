package br.gov.ce.semace.geosemacepersist_api.service.impl;

import br.gov.ce.semace.geosemacepersist_api.domain.entity.Camada;
import br.gov.ce.semace.geosemacepersist_api.domain.repository.ICamadaRepository;

import br.gov.ce.semace.geosemacepersist_api.service.interfaces.ICamadaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CamadaService implements ICamadaService {

    private final ICamadaRepository repository;

    @Override
    public List<Camada> getEntities(Camada filtro) {
        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreCase()
                .withIgnoreCase()
                .withIgnoreNullValues()
                .withStringMatcher(
                        ExampleMatcher.StringMatcher.CONTAINING);
        Example<Camada> example = Example.of(filtro, matcher);
        return repository.findAll(example);
    }

    @Override
    public List<Camada> getAll() {
        return repository.findAll();
    }

    @Override
    public List<Camada> getAtivas() {
        return repository.findByAtivoTrue();
    }

    @Override
    public Camada getEntityById(Long id) {
        return repository.findById(id).get();
    }

    @Override
    public Camada save(Camada objeto) {
        return repository.save(objeto);
    }

    @Override
    public Camada update(Camada objeto) {
        Camada camada = repository.findById(objeto.getId()).get();
        camada.setNome(objeto.getNome());
        camada.setUrl(objeto.getUrl());
        camada.setTipoDeCamada(objeto.getTipoDeCamada());
        camada.setNomeDaFonte(objeto.getNomeDaFonte());
        camada.setCamadaGeoserver(objeto.getCamadaGeoserver());
        camada.setFormatoPadrao(objeto.getFormatoPadrao());
        camada.setCampos(objeto.getCampos());
        camada.setFiltros(objeto.getFiltros());
        camada.setService(objeto.getService());
        camada.setVersion(objeto.getVersion());
        camada.setAtivo(objeto.isAtivo());
        camada.setCorCamada(objeto.getCorCamada());
        return repository.save(camada);
    }

    @Override
    public void delete(Long id) {
        Optional<Camada> camada = repository.findById(id);
        camada.ifPresent(repository::delete);
    }
}
