package br.gov.ce.semace.geosemace.service.interfaces;

import br.gov.ce.semace.geosemace.controller.dto.FiltroShapeDTO;
import br.gov.ce.semace.geosemace.controller.dto.ShapeDTO;
import br.gov.ce.semace.geosemace.controller.dto.ShapeResponseDTO;

import java.util.List;

public interface IShapeService {

    ShapeResponseDTO getAllByFiltro(FiltroShapeDTO filtro);

    ShapeResponseDTO getEntityById(Long id);
}
