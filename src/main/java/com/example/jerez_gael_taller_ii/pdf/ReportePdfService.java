package com.example.jerez_gael_taller_ii.pdf;

import com.example.jerez_gael_taller_ii.model.Empleado;
import com.example.jerez_gael_taller_ii.model.Proyecto;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;
import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportePdfService {

    public ByteArrayInputStream generarReporteEmpleados(List<Empleado> empleados) {
        Document document = new Document(PageSize.A4.rotate());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, new Color(33, 37, 41));
            Paragraph titulo = new Paragraph("Reporte Empresarial de Empleados, Departamentos y Proyectos", fontTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);

            Font fontSub = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.GRAY);
            String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            Paragraph subtitulo = new Paragraph("Generado el: " + fecha + " | Sistema de Gestión Empresarial", fontSub);
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            subtitulo.setSpacingAfter(15);
            document.add(subtitulo);

            PdfPTable table = new PdfPTable(6);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1.0f, 2.5f, 2.2f, 2.2f, 2.5f, 3.0f});

            String[] encabezados = {
                "ID", "Empleado", "Cargo / Salario",
                "Departamento (1:N)", "Especialidad (1:1)", "Proyectos Asignados (N:M)"
            };
            Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE);
            for (String col : encabezados) {
                PdfPCell cell = new PdfPCell(new Phrase(col, fontHeader));
                cell.setBackgroundColor(new Color(13, 110, 253));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setPadding(6);
                table.addCell(cell);
            }

            Font fontData = FontFactory.getFont(FontFactory.HELVETICA, 9, Color.BLACK);
            for (Empleado emp : empleados) {
                table.addCell(new Phrase(String.valueOf(emp.getId()), fontData));
                table.addCell(new Phrase(emp.getNombre() + "\n(" + emp.getCorreo() + ")", fontData));
                double salario = emp.getSalario() != null ? emp.getSalario() : 0.0;
                table.addCell(new Phrase(emp.getCargo() + "\n$" + String.format("%.2f", salario), fontData));

                String depto = (emp.getDepartamento() != null)
                        ? emp.getDepartamento().getNombre() + " (" + emp.getDepartamento().getUbicacion() + ")"
                        : "Sin asignar";
                table.addCell(new Phrase(depto, fontData));

                String perfil = (emp.getPerfilProfesional() != null)
                        ? emp.getPerfilProfesional().getEspecialidad()
                        : "Sin perfil";
                table.addCell(new Phrase(perfil, fontData));

                String proyectos = (emp.getProyectos() != null && !emp.getProyectos().isEmpty())
                        ? emp.getProyectos().stream().map(Proyecto::getNombre).collect(Collectors.joining(", "))
                        : "Ninguno";
                table.addCell(new Phrase(proyectos, fontData));
            }

            document.add(table);
            document.close();
        } catch (DocumentException e) {
            throw new RuntimeException("Error al generar el reporte PDF", e);
        }
        return new ByteArrayInputStream(out.toByteArray());
    }
}
