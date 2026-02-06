package ec.edu.espe.clienteservice.service.impl;

import ec.edu.espe.clienteservice.domain.Cliente;
import ec.edu.espe.clienteservice.dto.ClienteRequest;
import ec.edu.espe.clienteservice.exception.NotFoundException;
import ec.edu.espe.clienteservice.repository.ClienteRepository;
import ec.edu.espe.clienteservice.service.ClienteService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repo;

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Cliente findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Cliente no encontrado: " + id));
    }

    @Override
    public Cliente create(ClienteRequest r) {
        Cliente c = Cliente.builder()
                .nombres(r.getNombres())
                .identificacion(r.getIdentificacion())
                .email(r.getEmail())
                .telefono(r.getTelefono())
                .build();
        return repo.save(c);
    }

    @Override
    public Cliente update(Long id, ClienteRequest r) {
        Cliente c = findById(id);
        c.setNombres(r.getNombres());
        c.setIdentificacion(r.getIdentificacion());
        c.setEmail(r.getEmail());
        c.setTelefono(r.getTelefono());
        return repo.save(c);
    }

    @Override
    public void delete(Long id) {
        Cliente c = findById(id);
        repo.delete(c);
    }
}