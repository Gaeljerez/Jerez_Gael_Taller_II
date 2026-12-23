package com.example.jerez_gael_taller_ii.rest;

import com.example.jerez_gael_taller_ii.model.PerfilProfesional;
import com.example.jerez_gael_taller_ii.service.PerfilProfesionalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/perfiles")
public class PerfilProfesionalRestController {

    private final PerfilProfesionalService service;

    public PerfilProfesionalRestController(PerfilProfesionalService service) {
        this.service = service;
    }

    @GetMapping
    public List<PerfilProfesional> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PerfilProfesional> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<PerfilProfesional> crear(@Valid @RequestBody PerfilProfesional perfil) {
        return ResponseEntity.ok(service.guardar(perfil));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PerfilProfesional> actualizar(@PathVariable Long id, @Valid @RequestBody PerfilProfesional datos) {
        PerfilProfesional existente = service.buscarPorId(id);
        existente.setEspecialidad(datos.getEspecialidad());
        existente.setTelefono(datos.getTelefono());
        existente.setLinkedinUrl(datos.getLinkedinUrl());
        return ResponseEntity.ok(service.guardar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
