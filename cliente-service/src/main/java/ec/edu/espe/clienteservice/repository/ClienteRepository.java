package ec.edu.espe.clienteservice.repository;


import ec.edu.espe.clienteservice.domain.Cliente;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByIdentificacion(String identificacion);
    boolean existsByEmail(String email);
}
