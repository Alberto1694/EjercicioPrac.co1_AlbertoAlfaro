package com.salon.belleza.service;

import com.salon.belleza.domain.Categoria;
import java.util.List;

public interface CategoriaService {

    List<Categoria> listar();

    Categoria obtenerPorId(Long id);

    Categoria guardar(Categoria categoria);

    void eliminar(Long id);
}
