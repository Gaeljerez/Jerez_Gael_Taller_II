package com.example.jerez_gael_taller_ii.repository;

import com.example.jerez_gael_taller_ii.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    @Query("SELECT DISTINCT e FROM Empleado e LEFT JOIN FETCH e.departamento LEFT JOIN FETCH e.perfilProfesional LEFT JOIN FETCH e.proyectos")
    List<Empleado> findAllCompletoParaReporte();
}
