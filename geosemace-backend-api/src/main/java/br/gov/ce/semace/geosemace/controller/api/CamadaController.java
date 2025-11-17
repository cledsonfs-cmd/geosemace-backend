package br.gov.ce.semace.geosemace.controller.api;

import br.gov.ce.semace.geosemace.controller.dto.CamadaDTO;
import br.gov.ce.semace.geosemace.service.interfaces.ICamadaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Description;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/camadas")
@Tag(name = "Camadas")
public class CamadaController {

    private final ICamadaService service;
    private final ModelMapper modelMapper;

    @GetMapping
    @Operation(description = "Restorna uma lista de objetos")
    public ResponseEntity<List<CamadaDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    @Operation(description = "Restorna um  objeto com base em um ID fornecido")
    public ResponseEntity<CamadaDTO> getEntityById(@PathVariable("id") long id) {
        return ResponseEntity.ok(service.getEntityById(id));
    }

    @PostMapping("/filtro")
    @Operation(description = "Restorna uma lista de objetos com base em um filtro")
    public ResponseEntity<List<CamadaDTO>> getEntities(@RequestBody CamadaDTO filtro) {
        return ResponseEntity.ok(service.getEntities(filtro));
    }

    @PostMapping
    @Operation(description = "Salva um objeto")
    public ResponseEntity<CamadaDTO> save(@RequestBody CamadaDTO dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @PutMapping
    @Operation(description = "Atualiza um objeto")
    public ResponseEntity<CamadaDTO> update(@RequestBody CamadaDTO dto) {
        return ResponseEntity.ok(service.update(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(description = "Deleta um objeto")
    public ResponseEntity<String> delete(@PathVariable("id") long id) {

        service.delete(id);

        return ResponseEntity.ok("Operação efetuada com sucesso!");
    }

    @GetMapping("/totais")
    @Operation(description = "Retoran uma totlização")
    public ResponseEntity<Map<String, Integer>> getTotais() {
        return ResponseEntity.ok(service.getTotais());
    }

    @GetMapping("/ativas")
    @Operation(description = "Restorna uma lista de objetos ativos")
    public ResponseEntity<List<CamadaDTO>> getAtivas() {
        return ResponseEntity.ok(service.getAtivas());
    }

}
