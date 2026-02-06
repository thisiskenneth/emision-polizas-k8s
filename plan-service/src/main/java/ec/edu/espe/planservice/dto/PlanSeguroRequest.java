package ec.edu.espe.planservice.dto;

import ec.edu.espe.planservice.domain.TipoPlan;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanSeguroRequest {

    @NotBlank
    @Size(min = 2, max = 120)
    private String nombre;

    @NotNull
    private TipoPlan tipo;

    @NotNull
    @DecimalMin(value = "0.00", inclusive = false)
    private BigDecimal primaBase;

    @NotNull
    @DecimalMin(value = "0.00", inclusive = false)
    private BigDecimal coberturaMax;
}