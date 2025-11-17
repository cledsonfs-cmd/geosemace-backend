package br.gov.ce.semace.geosemace.service.interfaces;

import java.util.List;
import java.util.Map;

public interface IBasicService<C, T, F> {

    List<C> getEntities(F filtro);

    List<C> getAll();

    List<C> getAtivas();

    C getEntityById(T id);

    C save(C objeto);

    C update(C objeto);

    void delete(T id);

    Map<String, Integer> getTotais();
}