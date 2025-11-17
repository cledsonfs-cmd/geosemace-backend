package br.gov.ce.semace.geosemacepersist_api.service.interfaces;

import java.util.List;

public interface IBasicService <C, T, F> {

    List<C> getEntities(F filtro);

    List<C> getAll();

    List<C> getAtivas();

    C getEntityById(T id);

    C save(C objeto);

    C update(C objeto);

    void delete(T id);
}