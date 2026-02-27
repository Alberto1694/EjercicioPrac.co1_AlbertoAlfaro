package com.salon.belleza.service;

import com.salon.belleza.domain.Servicio;
import java.util.List;

public interface ServicioService {

    List<Servicio> listar();

    Servicio obtenerPorId(Long id);

    Servicio guardar(Servicio servicio);

    void eliminar(Long id);
}
