package com.spring_app.Entidad;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NonNull;

@Data
@Entity
@Table(name ="tabla_registros")
public class Registro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 3, max = 100)
    private String nombre;

    @Size(min = 5, max = 500)
    private String descripcion;

    private Double precio;

    @Size(max = 50)
    private String categoria;

    @Pattern(regexp = "^(Disponible|No disponible)$")
    private String disponibilidad;

    public Registro() {
    }
}
