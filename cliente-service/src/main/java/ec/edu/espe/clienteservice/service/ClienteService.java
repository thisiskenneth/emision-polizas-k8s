package ec.edu.espe.clienteservice.service;

import ec.edu.espe.clienteservice.domain.Cliente;
import ec.edu.espe.clienteservice.dto.ClienteRequest;


import java.util.List;

public interface ClienteService {
    List<Cliente> findAll();
    Cliente findById(Long id);
    Cliente create(ClienteRequest request);
    Cliente update(Long id, ClienteRequest request);
    void delete(Long id);
}