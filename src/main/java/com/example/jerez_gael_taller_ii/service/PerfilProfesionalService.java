package com.example.jerez_gael_taller_ii.service;

import com.example.jerez_gael_taller_ii.model.PerfilProfesional;
import com.example.jerez_gael_taller_ii.repository.PerfilProfesionalRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PerfilProfesionalService {

    private final PerfilProfesionalRepository repository;

    public PerfilProfesionalService(PerfilProfesionalRepository repository) {
        this.repository = repository;
    }

    public List<PerfilProfesional> listarTodos() {
        return repository.findAll();
    }

    public PerfilProfesional buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Perfil no encontrado: " + id));
    }

    public PerfilProfesional guardar(PerfilProfesional perfil) {
        return repository.save(perfil);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
