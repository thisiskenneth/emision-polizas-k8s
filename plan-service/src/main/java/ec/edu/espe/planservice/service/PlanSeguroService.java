package ec.edu.espe.planservice.service;

import ec.edu.espe.planservice.domain.PlanSeguro;
import ec.edu.espe.planservice.dto.PlanSeguroRequest;


import java.util.List;

public interface PlanSeguroService {
    List<PlanSeguro> findAll();
    PlanSeguro findById(Long id);
    PlanSeguro create(PlanSeguroRequest request);
    PlanSeguro update(Long id, PlanSeguroRequest request);
    void delete(Long id);
}