package com.example.Examen1Back2.repositorios;

import com.example.Examen1Back2.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {
}

