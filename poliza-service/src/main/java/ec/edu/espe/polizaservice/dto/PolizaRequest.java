package ec.edu.espe.polizaservice.dto;

import ec.edu.espe.polizaservice.domain.EstadoPoliza;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PolizaRequest {

    @NotBlank
    @Size(min = 3, max = 40)
    private String numeroPoliza;

    @NotNull
    private LocalDate fechaInicio;

    @NotNull
    private LocalDate fechaFin;

    @NotNull
    @DecimalMin(value = "0.00", inclusive = false)
    private BigDecimal primaMensual;

    @NotNull
    private EstadoPoliza estado;

    @NotNull
    @Positive
    private Long clienteId;

    @NotNull
    @Positive
    private Long planSeguroId;
}