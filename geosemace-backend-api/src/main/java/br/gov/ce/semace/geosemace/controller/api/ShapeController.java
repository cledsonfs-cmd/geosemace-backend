package br.gov.ce.semace.geosemace.controller.api;

import br.gov.ce.semace.geosemace.controller.dto.CamadaDTO;
import br.gov.ce.semace.geosemace.controller.dto.FiltroShapeDTO;
import br.gov.ce.semace.geosemace.controller.dto.ShapeDTO;
import br.gov.ce.semace.geosemace.controller.dto.ShapeResponseDTO;
import br.gov.ce.semace.geosemace.service.interfaces.IShapeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Description;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/shapes")
@Tag(name = "Shapes")
public class ShapeController {

    private final IShapeService service;
    private final ModelMapper modelMapper;

    @GetMapping("/{id}")
    @Operation(description = "Restorna um objeto com base em um ID fornecido")
    public ResponseEntity<ShapeResponseDTO> getEntityById(@PathVariable("id") long id) {
        return ResponseEntity.ok(service.getEntityById(id));
    }

    @PostMapping("/filtro")
    @Operation(description = "Restorna uma lista de objetos com base em um filtro")
    public ResponseEntity<ShapeResponseDTO> getAllByFiltro(@RequestBody FiltroShapeDTO filtro) {
        return ResponseEntity.ok(service.getAllByFiltro(filtro));
    }
}
