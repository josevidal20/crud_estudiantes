package com.example.controller;

import com.example.dao.DocenteDAO;
import com.example.model.Docente;
import java.util.List;

public class DocenteController {

    private final DocenteDAO docenteDAO;

    public DocenteController() {
        this.docenteDAO = new DocenteDAO();
    }

    public List<Docente> obtenerTodos() {
        return docenteDAO.obtenerTodos();
    }
    
    public Docente obtenerDocentePorId(int id) {
        return docenteDAO.obtenerPorId(id);
    }

    public boolean crearDocente(Docente nuevoDocente) {
        if (nuevoDocente.getNombreDocente() == null || nuevoDocente.getNombreDocente().trim().isEmpty()) {
            System.err.println("La validación falló, El nombre del docente es obligatorio.");
            return false;
        }
        return docenteDAO.insertar(nuevoDocente);
    }
    
    public boolean actualizarDocente(Docente docenteActualizado) {
        if (docenteActualizado.getDocenteId() <= 0) {
            System.err.println("La validación falló,  El ID del docente es necesario para actualizar.");
            return false;
        }
        return docenteDAO.actualizar(docenteActualizado);
    }
    
    public boolean eliminarDocente(int id) {
        if (id <= 0) {
            System.err.println("La validación falló,  ID no válido para eliminar.");
            return false;
        }
        return docenteDAO.eliminar(id);
    }
}