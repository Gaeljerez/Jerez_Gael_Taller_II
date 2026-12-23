package com.example.jerez_gael_taller_ii.rest;

import com.example.jerez_gael_taller_ii.model.Empleado;
import com.example.jerez_gael_taller_ii.service.EmpleadoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoRestController {

    private final EmpleadoService service;

    public EmpleadoRestController(EmpleadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Empleado> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Empleado> crear(@Valid @RequestBody Empleado empleado) {
        return ResponseEntity.ok(service.guardar(empleado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizar(@PathVariable Long id, @Valid @RequestBody Empleado datos) {
        Empleado existente = service.buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setCorreo(datos.getCorreo());
        existente.setCargo(datos.getCargo());
        existente.setSalario(datos.getSalario());
        existente.setDepartamento(datos.getDepartamento());
        existente.setPerfilProfesional(datos.getPerfilProfesional());
        existente.setProyectos(datos.getProyectos());
        return ResponseEntity.ok(service.guardar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
