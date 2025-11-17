package br.gov.ce.semace.geosemacepersist_api.domain.repository;

import br.gov.ce.semace.geosemacepersist_api.domain.entity.Camada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICamadaRepository extends JpaRepository<Camada,Long> {

    List<Camada> findByAtivoTrue();
}
