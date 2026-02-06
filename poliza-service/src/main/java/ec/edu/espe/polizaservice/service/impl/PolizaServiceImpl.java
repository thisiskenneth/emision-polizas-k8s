package ec.edu.espe.polizaservice.service.impl;

import ec.edu.espe.polizaservice.client.ClienteClient;
import ec.edu.espe.polizaservice.client.PlanClient;
import ec.edu.espe.polizaservice.domain.EstadoPoliza;
import ec.edu.espe.polizaservice.domain.Poliza;
import ec.edu.espe.polizaservice.dto.PolizaRequest;
import ec.edu.espe.polizaservice.exception.BadRequestException;
import ec.edu.espe.polizaservice.exception.NotFoundException;
import ec.edu.espe.polizaservice.repository.PolizaRepository;
import ec.edu.espe.polizaservice.service.PolizaService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PolizaServiceImpl implements PolizaService {

    private final PolizaRepository repo;
    private final ClienteClient clienteClient;
    private final PlanClient planClient;

    @Override
    @Transactional(readOnly = true)
    public List<Poliza> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Poliza findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Póliza no encontrada: " + id));
    }

    @Override
    public Poliza create(PolizaRequest r) {
        validarReferencias(r.getClienteId(), r.getPlanSeguroId());

        if (repo.existsByNumeroPoliza(r.getNumeroPoliza())) {
            throw new BadRequestException("numeroPoliza ya existe: " + r.getNumeroPoliza());
        }

        if (r.getFechaFin().isBefore(r.getFechaInicio())) {
            throw new BadRequestException("fechaFin no puede ser menor que fechaInicio");
        }

        Poliza p = Poliza.builder()
                .numeroPoliza(r.getNumeroPoliza())
                .fechaInicio(r.getFechaInicio())
                .fechaFin(r.getFechaFin())
                .primaMensual(r.getPrimaMensual())
                .estado(r.getEstado())
                .clienteId(r.getClienteId())
                .planSeguroId(r.getPlanSeguroId())
                .build();

        return repo.save(p);
    }

    @Override
    public Poliza update(Long id, PolizaRequest r) {
        validarReferencias(r.getClienteId(), r.getPlanSeguroId());

        Poliza p = findById(id);

        if (!p.getNumeroPoliza().equals(r.getNumeroPoliza()) && repo.existsByNumeroPoliza(r.getNumeroPoliza())) {
            throw new BadRequestException("numeroPoliza ya existe: " + r.getNumeroPoliza());
        }

        if (r.getFechaFin().isBefore(r.getFechaInicio())) {
            throw new BadRequestException("fechaFin no puede ser menor que fechaInicio");
        }

        p.setNumeroPoliza(r.getNumeroPoliza());
        p.setFechaInicio(r.getFechaInicio());
        p.setFechaFin(r.getFechaFin());
        p.setPrimaMensual(r.getPrimaMensual());
        p.setEstado(r.getEstado());
        p.setClienteId(r.getClienteId());
        p.setPlanSeguroId(r.getPlanSeguroId());

        return repo.save(p);
    }

    @Override
    public void delete(Long id) {
        Poliza p = findById(id);
        repo.delete(p);
    }

    @Override
    public Poliza cancelar(Long id) {
        Poliza p = findById(id);
        p.setEstado(EstadoPoliza.CANCELADA);
        return repo.save(p);
    }

    private void validarReferencias(Long clienteId, Long planId) {
        boolean clienteOk = clienteClient.existsById(clienteId);
        if (!clienteOk) throw new BadRequestException("Cliente no existe: " + clienteId);

        boolean planOk = planClient.existsById(planId);
        if (!planOk) throw new BadRequestException("PlanSeguro no existe: " + planId);
    }
}