package com.example.jerez_gael_taller_ii.controller;

import com.example.jerez_gael_taller_ii.model.Empleado;
import com.example.jerez_gael_taller_ii.pdf.ReportePdfService;
import com.example.jerez_gael_taller_ii.service.DepartamentoService;
import com.example.jerez_gael_taller_ii.service.EmpleadoService;
import com.example.jerez_gael_taller_ii.service.PerfilProfesionalService;
import com.example.jerez_gael_taller_ii.service.ProyectoService;
import jakarta.validation.Valid;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@Controller
@RequestMapping("/empleados")
public class EmpleadoWebController {

    private final EmpleadoService empleadoService;
    private final DepartamentoService departamentoService;
    private final PerfilProfesionalService perfilService;
    private final ProyectoService proyectoService;
    private final ReportePdfService reportePdfService;

    public EmpleadoWebController(
            EmpleadoService empleadoService,
            DepartamentoService departamentoService,
            PerfilProfesionalService perfilService,
            ProyectoService proyectoService,
            ReportePdfService reportePdfService) {
        this.empleadoService = empleadoService;
        this.departamentoService = departamentoService;
        this.perfilService = perfilService;
        this.proyectoService = proyectoService;
        this.reportePdfService = reportePdfService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("empleados", empleadoService.listarParaReporte());
        return "empleados/lista";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("empleado", new Empleado());
        cargarCatalogos(model);
        return "empleados/formulario";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("empleado", empleadoService.buscarPorId(id));
        cargarCatalogos(model);
        return "empleados/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Empleado empleado, BindingResult result, Model model) {
        if (result.hasErrors()) {
            cargarCatalogos(model);
            return "empleados/formulario";
        }
        empleadoService.guardar(empleado);
        return "redirect:/empleados";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        empleadoService.eliminar(id);
        return "redirect:/empleados";
    }

    @GetMapping("/reporte/pdf")
    public ResponseEntity<InputStreamResource> descargarPdf() {
        List<Empleado> empleados = empleadoService.listarParaReporte();
        ByteArrayInputStream bis = reportePdfService.generarReporteEmpleados(empleados);

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=reporte_empleados.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(bis));
    }

    private void cargarCatalogos(Model model) {
        model.addAttribute("departamentos", departamentoService.listarTodos());
        model.addAttribute("perfiles", perfilService.listarTodos());
        model.addAttribute("proyectos", proyectoService.listarTodos());
    }
}
