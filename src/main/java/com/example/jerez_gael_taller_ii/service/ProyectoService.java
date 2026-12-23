package com.example.jerez_gael_taller_ii.service;

import com.example.jerez_gael_taller_ii.model.Proyecto;
import com.example.jerez_gael_taller_ii.repository.ProyectoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProyectoService {

    private final ProyectoRepository repository;

    public ProyectoService(ProyectoRepository repository) {
        this.repository = repository;
    }

    public List<Proyecto> listarTodos() {
        return repository.findAll();
    }

    public Proyecto buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Proyecto no encontrado: " + id));
    }

    public Proyecto guardar(Proyecto proyecto) {
        return repository.save(proyecto);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
