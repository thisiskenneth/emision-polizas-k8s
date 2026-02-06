package ec.edu.espe.clienteservice.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteRequest {

    @NotBlank
    @Size(min = 2, max = 120)
    private String nombres;

    @NotBlank
    @Size(min = 5, max = 30)
    private String identificacion;

    @NotBlank
    @Email
    @Size(max = 120)
    private String email;

    @NotBlank
    @Size(min = 7, max = 25)
    private String telefono;
}