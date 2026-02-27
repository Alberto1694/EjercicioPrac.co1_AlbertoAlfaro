package com.salon.belleza.service;

import com.salon.belleza.domain.Reserva;
import java.util.List;

public interface ReservaService {

    List<Reserva> listar();

    Reserva obtenerPorId(Long id);

    Reserva guardar(Reserva reserva);

    void eliminar(Long id);
}
