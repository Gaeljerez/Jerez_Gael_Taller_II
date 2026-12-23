package com.example.jerez_gael_taller_ii.service;

import com.example.jerez_gael_taller_ii.model.Departamento;
import com.example.jerez_gael_taller_ii.repository.DepartamentoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartamentoService {

    private final DepartamentoRepository repository;

    public DepartamentoService(DepartamentoRepository repository) {
        this.repository = repository;
    }

    public List<Departamento> listarTodos() {
        return repository.findAll();
    }

    public Departamento buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Departamento no encontrado: " + id));
    }

    public Departamento guardar(Departamento departamento) {
        return repository.save(departamento);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
