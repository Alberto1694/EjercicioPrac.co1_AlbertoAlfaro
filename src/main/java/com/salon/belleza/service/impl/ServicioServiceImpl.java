package com.salon.belleza.service.impl;

import com.salon.belleza.domain.Servicio;
import com.salon.belleza.repository.ServicioRepository;
import com.salon.belleza.service.ServicioService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioServiceImpl(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    @Override
    public List<Servicio> listar() {
        return servicioRepository.findAll();
    }

    @Override
    public Servicio obtenerPorId(Long id) {
        return servicioRepository.findById(id).orElse(null);
    }

    @Override
    public Servicio guardar(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    @Override
    public void eliminar(Long id) {
        servicioRepository.deleteById(id);
    }
}
