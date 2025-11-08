package com.example.controller;

import com.example.dao.EstudianteDAO;
import com.example.model.Estudiante;
import java.util.List;

public class EstudianteController {

    private final EstudianteDAO estudianteDAO;

    public EstudianteController() {
        this.estudianteDAO = new EstudianteDAO();
    }

    public List<Estudiante> obtenerTodos() {
        return estudianteDAO.obtenerTodos();
    }
    
    public Estudiante obtenerEstudiantePorId(int id) {
        return estudianteDAO.obtenerPorId(id);
    }

    public boolean crearEstudiante(Estudiante nuevoEstudiante) {
        if (nuevoEstudiante.getNombre() == null || nuevoEstudiante.getNombre().trim().isEmpty()) {
            System.err.println("La validación falló: El nombre del estudiante es obligatorio.");
            return false;
        }
        
        return estudianteDAO.insertar(nuevoEstudiante);
    }
    
    public boolean actualizarEstudiante(Estudiante estudianteActualizado) {
        if (estudianteActualizado.getEstudianteId() <= 0) {
            System.err.println("La validación falló, El ID del estudiante es necesario para actualizar.");
            return false;
        }
        if (estudianteActualizado.getNombre() == null || estudianteActualizado.getNombre().trim().isEmpty()) {
             System.err.println("La validación falló,  El nombre del estudiante es obligatorio");
            return false;
        }
        
        return estudianteDAO.actualizar(estudianteActualizado);
    }
}