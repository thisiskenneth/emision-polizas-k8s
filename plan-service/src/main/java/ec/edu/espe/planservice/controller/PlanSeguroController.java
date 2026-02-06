package ec.edu.espe.planservice.controller;

import ec.edu.espe.planservice.domain.PlanSeguro;
import ec.edu.espe.planservice.dto.PlanSeguroRequest;
import ec.edu.espe.planservice.service.PlanSeguroService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planes")
@RequiredArgsConstructor
public class PlanSeguroController {

    private final PlanSeguroService service;

    @GetMapping
    public List<PlanSeguro> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public PlanSeguro get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlanSeguro create(@Valid @RequestBody PlanSeguroRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public PlanSeguro update(@PathVariable Long id, @Valid @RequestBody PlanSeguroRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}