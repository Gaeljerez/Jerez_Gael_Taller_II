package com.example.jerez_gael_taller_ii.rest;

import com.example.jerez_gael_taller_ii.model.Proyecto;
import com.example.jerez_gael_taller_ii.service.ProyectoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoRestController {

    private final ProyectoService service;

    public ProyectoRestController(ProyectoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Proyecto> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proyecto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Proyecto> crear(@Valid @RequestBody Proyecto proyecto) {
        return ResponseEntity.ok(service.guardar(proyecto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Proyecto> actualizar(@PathVariable Long id, @Valid @RequestBody Proyecto datos) {
        Proyecto existente = service.buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setPresupuesto(datos.getPresupuesto());
        existente.setFechaInicio(datos.getFechaInicio());
        return ResponseEntity.ok(service.guardar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
