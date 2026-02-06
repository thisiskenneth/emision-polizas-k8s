package ec.edu.espe.polizaservice.controller;

import ec.edu.espe.polizaservice.domain.Poliza;
import ec.edu.espe.polizaservice.dto.PolizaRequest;
import ec.edu.espe.polizaservice.service.PolizaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/polizas")
@RequiredArgsConstructor
public class PolizaController {

    private final PolizaService service;

    @GetMapping
    public List<Poliza> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Poliza get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Poliza create(@Valid @RequestBody PolizaRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public Poliza update(@PathVariable Long id, @Valid @RequestBody PolizaRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PatchMapping("/{id}/cancelar")
    public Poliza cancelar(@PathVariable Long id) {
        return service.cancelar(id);
    }
}