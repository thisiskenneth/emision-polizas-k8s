package ec.edu.espe.planservice.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "planes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanSeguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TipoPlan tipo;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal primaBase;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal coberturaMax;
}