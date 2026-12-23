package com.example.jerez_gael_taller_ii.config;

import com.example.jerez_gael_taller_ii.model.*;
import com.example.jerez_gael_taller_ii.repository.*;
import com.example.jerez_gael_taller_ii.service.EmpleadoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(
            DepartamentoRepository deptRepo, PerfilProfesionalRepository perfRepo,
            ProyectoRepository projRepo, EmpleadoService empService) {
        return args -> {
            if (!empService.listarTodos().isEmpty()) return;

            Departamento ti = deptRepo.findAll().stream()
                    .filter(d -> "Tecnología".equals(d.getNombre())).findFirst()
                    .orElseGet(() -> {
                        Departamento d = new Departamento();
                        d.setNombre("Tecnología");
                        d.setUbicacion("Quito - Edificio Norte");
                        return deptRepo.save(d);
                    });

            Departamento datos = deptRepo.findAll().stream()
                    .filter(d -> "Analítica y Datos".equals(d.getNombre())).findFirst()
                    .orElseGet(() -> {
                        Departamento d = new Departamento();
                        d.setNombre("Analítica y Datos");
                        d.setUbicacion("Quito - Piso 4");
                        return deptRepo.save(d);
                    });

            PerfilProfesional p1 = perfRepo.findAll().stream()
                    .filter(p -> "Arquitectura Backend & Cloud".equals(p.getEspecialidad())).findFirst()
                    .orElseGet(() -> {
                        PerfilProfesional p = new PerfilProfesional();
                        p.setEspecialidad("Arquitectura Backend & Cloud");
                        p.setTelefono("0990000001");
                        p.setLinkedinUrl("https://linkedin.com/in/ejemplo-backend");
                        return perfRepo.save(p);
                    });

            PerfilProfesional p2 = perfRepo.findAll().stream()
                    .filter(p -> "Ingeniería de Datos & SQL".equals(p.getEspecialidad())).findFirst()
                    .orElseGet(() -> {
                        PerfilProfesional p = new PerfilProfesional();
                        p.setEspecialidad("Ingeniería de Datos & SQL");
                        p.setTelefono("0990000002");
                        p.setLinkedinUrl("https://linkedin.com/in/ejemplo-datos");
                        return perfRepo.save(p);
                    });

            Proyecto pr1 = projRepo.findAll().stream()
                    .filter(pr -> "Portal ERP v2".equals(pr.getNombre())).findFirst()
                    .orElseGet(() -> {
                        Proyecto pr = new Proyecto();
                        pr.setNombre("Portal ERP v2");
                        pr.setPresupuesto(45000.0);
                        pr.setFechaInicio(LocalDate.of(2026, 2, 1));
                        return projRepo.save(pr);
                    });

            Proyecto pr2 = projRepo.findAll().stream()
                    .filter(pr -> "Warehouse dbt".equals(pr.getNombre())).findFirst()
                    .orElseGet(() -> {
                        Proyecto pr = new Proyecto();
                        pr.setNombre("Warehouse dbt");
                        pr.setPresupuesto(30000.0);
                        pr.setFechaInicio(LocalDate.of(2026, 5, 15));
                        return projRepo.save(pr);
                    });

            Empleado e1 = new Empleado();
            e1.setNombre("Gael Jerez");
            e1.setCorreo("gael.jerez@empresa.ec");
            e1.setCargo("Desarrollador Backend");
            e1.setSalario(1850.0);
            e1.setDepartamento(ti);
            e1.setPerfilProfesional(p1);
            e1.setProyectos(Set.of(pr1, pr2));

            Empleado e2 = new Empleado();
            e2.setNombre("Valeria Paredes");
            e2.setCorreo("valeria.paredes@empresa.ec");
            e2.setCargo("Analista de Datos");
            e2.setSalario(1720.0);
            e2.setDepartamento(datos);
            e2.setPerfilProfesional(p2);
            e2.setProyectos(Set.of(pr2));

            empService.guardar(e1);
            empService.guardar(e2);
        };
    }
}
