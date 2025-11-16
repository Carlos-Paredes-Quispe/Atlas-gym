package com.upc.proyecto_atlas.repositorio;

import com.upc.proyecto_atlas.entidades.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClienteRepositorio extends JpaRepository<Cliente, String> {
}
