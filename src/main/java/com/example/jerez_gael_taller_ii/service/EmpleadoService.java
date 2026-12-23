package com.example.jerez_gael_taller_ii.service;

import com.example.jerez_gael_taller_ii.model.Empleado;
import com.example.jerez_gael_taller_ii.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmpleadoService {

    private final EmpleadoRepository repository;

    public EmpleadoService(EmpleadoRepository repository) {
        this.repository = repository;
    }

    public List<Empleado> listarTodos() {
        return repository.findAll();
    }

    public List<Empleado> listarParaReporte() {
        return repository.findAllCompletoParaReporte();
    }

    public Empleado buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Empleado no encontrado: " + id));
    }

    public Empleado guardar(Empleado empleado) {
        return repository.save(empleado);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
