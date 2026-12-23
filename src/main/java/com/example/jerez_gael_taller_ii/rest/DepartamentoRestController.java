package com.example.jerez_gael_taller_ii.rest;

import com.example.jerez_gael_taller_ii.model.Departamento;
import com.example.jerez_gael_taller_ii.service.DepartamentoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
public class DepartamentoRestController {

    private final DepartamentoService service;

    public DepartamentoRestController(DepartamentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Departamento> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Departamento> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Departamento> crear(@Valid @RequestBody Departamento departamento) {
        return ResponseEntity.ok(service.guardar(departamento));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Departamento> actualizar(@PathVariable Long id, @Valid @RequestBody Departamento datos) {
        Departamento existente = service.buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setUbicacion(datos.getUbicacion());
        return ResponseEntity.ok(service.guardar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
