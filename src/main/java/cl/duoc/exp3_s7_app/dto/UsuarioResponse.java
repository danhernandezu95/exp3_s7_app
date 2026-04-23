package cl.duoc.exp3_s7_app.dto;

import org.springframework.hateoas.RepresentationModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class UsuarioResponse extends RepresentationModel<UsuarioResponse> {
    Long id;

    String nombre;

    String email;
}
