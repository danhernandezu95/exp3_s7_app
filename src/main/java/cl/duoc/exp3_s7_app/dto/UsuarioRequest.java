package cl.duoc.exp3_s7_app.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioRequest {
    @PositiveOrZero(message = "id usuario debe ser mayor o igual que 0")
    Long id;

    @NotBlank(message = "debe ingresar nombre usuario")
    String nombre;

    @NotBlank(message = "debe ingresar email")
    @Email(message = "debe ingresar un email valido")
    String email;
}
