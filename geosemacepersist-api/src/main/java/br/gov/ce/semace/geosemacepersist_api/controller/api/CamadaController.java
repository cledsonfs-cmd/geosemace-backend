package br.gov.ce.semace.geosemacepersist_api.controller.api;

import br.gov.ce.semace.geosemacepersist_api.controller.dto.CamadaDTO;
import br.gov.ce.semace.geosemacepersist_api.domain.entity.Camada;
import br.gov.ce.semace.geosemacepersist_api.service.interfaces.ICamadaService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/camadas")
public class CamadaController {

    private final ICamadaService service;
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<List<CamadaDTO>> getAll() {
        List<CamadaDTO> dtos = service.getAll()
                .stream()
                .map(entity -> modelMapper.map(entity, CamadaDTO.class))
                .toList();

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CamadaDTO> getEntityById(@PathVariable("id") long id) {
        Camada entity = service.getEntityById(id);
        CamadaDTO dto = modelMapper.map(entity, CamadaDTO.class);

        return ResponseEntity.ok(dto);
    }

    @PostMapping("/filtro")
    public ResponseEntity<List<CamadaDTO>> getEntities(@RequestBody Camada filtro) {
        List<CamadaDTO> dtos = service.getEntities(filtro)
                .stream()
                .map(entity -> modelMapper.map(entity, CamadaDTO.class))
                .toList();

        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<CamadaDTO> save(@RequestBody CamadaDTO dto) {
        Camada entity = modelMapper.map(dto, Camada.class);
        Camada saved = service.save(entity);
        return ResponseEntity.ok(modelMapper.map(saved, CamadaDTO.class));
    }


    @PutMapping
    public ResponseEntity<CamadaDTO> update(@RequestBody Camada dto) {
        Camada objeto = modelMapper.map(dto, Camada.class);
        Camada retorno = service.update(objeto);

        return ResponseEntity.ok(modelMapper.map(retorno, CamadaDTO.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CamadaDTO> delete(@PathVariable("id") long id) {
        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ativas")
    public ResponseEntity<List<CamadaDTO>> getAtivas() {
        List<CamadaDTO> dtos = service.getAtivas()
                .stream()
                .map(entity -> modelMapper.map(entity, CamadaDTO.class))
                .toList();

        return ResponseEntity.ok(dtos);
    }

}
