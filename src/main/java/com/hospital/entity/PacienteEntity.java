package com.hospital.entity;

import jakarta.persistence.*;

import jakarta.validation.constraints.*;

@Entity
@Table(name="pacientes")

public class PacienteEntity {

    @Id
    @GeneratedValue(strategy=
            GenerationType.IDENTITY)

    private Long id;

    @NotBlank
    private String nombre;

    @Min(0)
    private Integer edad;

    @Email
    private String correo;

    @NotBlank
    private String telefono;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id=id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(
            String nombre) {

        this.nombre=nombre;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(
            Integer edad) {

        this.edad=edad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(
            String correo) {

        this.correo=correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(
            String telefono) {

        this.telefono=telefono;
    }

}