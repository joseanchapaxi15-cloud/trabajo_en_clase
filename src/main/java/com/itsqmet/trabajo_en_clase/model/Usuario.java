package com.itsqmet.trabajo_en_clase.model;
import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;



@Entity
@Table(name="usuarios")
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy  = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "El username es obligatorio")
    @Column(unique = true,nullable = false)
    private String username;

    @NotBlank(message = "el campo contraseña debe ser obligatorio")
    @Column(nullable = false)
    private String contraseña;

    @NotBlank(message = "El email es obligatorio")
    @Column(unique = true,nullable = false)
    private String email;



}
