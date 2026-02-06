package ec.edu.espe.clienteservice.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "clientes",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_clientes_identificacion", columnNames = "identificacion"),
                @UniqueConstraint(name = "uk_clientes_email", columnNames = "email")
        }
)

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombres;

    @Column(nullable = false, length = 30)
    private String identificacion;

    @Column(nullable = false, length = 120)
    private String email;

    @Column(nullable = false, length = 25)
    private String telefono;
}
