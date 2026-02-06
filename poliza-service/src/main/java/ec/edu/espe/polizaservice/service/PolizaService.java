package ec.edu.espe.polizaservice.service;

import ec.edu.espe.polizaservice.domain.Poliza;
import ec.edu.espe.polizaservice.dto.PolizaRequest;


import java.util.List;

public interface PolizaService {
    List<Poliza> findAll();
    Poliza findById(Long id);
    Poliza create(PolizaRequest request);
    Poliza update(Long id, PolizaRequest request);
    void delete(Long id);
    Poliza cancelar(Long id);
}