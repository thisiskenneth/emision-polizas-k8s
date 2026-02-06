package ec.edu.espe.polizaservice.repository;


import ec.edu.espe.polizaservice.domain.Poliza;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PolizaRepository extends JpaRepository<Poliza, Long> {
    Optional<Poliza> findByNumeroPoliza(String numeroPoliza);
    boolean existsByNumeroPoliza(String numeroPoliza);
}