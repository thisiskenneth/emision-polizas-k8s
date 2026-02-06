package ec.edu.espe.planservice.service.impl;

import ec.edu.espe.planservice.domain.PlanSeguro;
import ec.edu.espe.planservice.dto.PlanSeguroRequest;
import ec.edu.espe.planservice.exception.NotFoundException;
import ec.edu.espe.planservice.repository.PlanSeguroRepository;
import ec.edu.espe.planservice.service.PlanSeguroService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PlanSeguroServiceImpl implements PlanSeguroService {

    private final PlanSeguroRepository repo;

    @Override
    @Transactional(readOnly = true)
    public List<PlanSeguro> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PlanSeguro findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Plan no encontrado: " + id));
    }

    @Override
    public PlanSeguro create(PlanSeguroRequest r) {
        PlanSeguro p = PlanSeguro.builder()
                .nombre(r.getNombre())
                .tipo(r.getTipo())
                .primaBase(r.getPrimaBase())
                .coberturaMax(r.getCoberturaMax())
                .build();
        return repo.save(p);
    }

    @Override
    public PlanSeguro update(Long id, PlanSeguroRequest r) {
        PlanSeguro p = findById(id);
        p.setNombre(r.getNombre());
        p.setTipo(r.getTipo());
        p.setPrimaBase(r.getPrimaBase());
        p.setCoberturaMax(r.getCoberturaMax());
        return repo.save(p);
    }

    @Override
    public void delete(Long id) {
        PlanSeguro p = findById(id);
        repo.delete(p);
    }
}