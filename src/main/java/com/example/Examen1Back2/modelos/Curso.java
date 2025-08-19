package com.example.Examen1Back2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // 🔹 Corregí @Ge → @GeneratedValue
    private Integer id;

    private String nombre;

    @ManyToOne
    @JoinColumn(name = "fk_docente", referencedColumnName = "id") // 🔹 Quité el ";"
    @JsonBackReference(value = "docente-curso")
    private Docente docente;   // 🔹 Faltaba el ";" al final

    // Constructor vacío (obligatorio para JPA)
    public Curso() {
    }

    // Constructor con parámetros
    public Curso(Integer id, String nombre) {
        this.id = id;
        this.nombre = nombre;

    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }
}
