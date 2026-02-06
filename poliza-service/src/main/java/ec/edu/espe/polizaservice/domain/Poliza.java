package ec.edu.espe.polizaservice.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
        name = "polizas",
        uniqueConstraints = @UniqueConstraint(name = "uk_polizas_numero", columnNames = "numero_poliza")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Poliza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_poliza", nullable = false, length = 40)
    private String numeroPoliza;

    @Column(nullable = false)
    private LocalDate fechaInicio;

    @Column(nullable = false)
    private LocalDate fechaFin;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal primaMensual;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private EstadoPoliza estado;

    // “FK lógicas” (NO FK real entre DBs distintas)
    @Column(nullable = false)
    private Long clienteId;

    @Column(nullable = false)
    private Long planSeguroId;
}