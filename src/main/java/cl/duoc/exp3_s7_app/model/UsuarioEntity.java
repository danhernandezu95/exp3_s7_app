package cl.duoc.exp3_s7_app.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "USUARIOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "usuarios_gen")
    @SequenceGenerator(
        name = "usuarios_gen", 
        sequenceName = "USUARIO_SEQ",
        allocationSize = 1
    )
    Long id;

    @Column(nullable = false, length = 50)
    String nombre;

    @Column(nullable = false, length = 50)
    String email;

    @Column(name = "CREACION", nullable = false)
    LocalDateTime creacion;

    @Column(nullable = false)
    Boolean activo;
}
