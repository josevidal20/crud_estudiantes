package com.example.dao;

import com.example.config.DatabaseConnection;
import com.example.model.Estudiante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    private static final String SP_SELECT_ALL = "listar_estudiantes";
    private static final String SP_SELECT_BY_ID = "obtener_estudiante";
    private static final String SP_INSERT_ESTUDIANTE = 
        "crear_estudiante}"; 
    private static final String SP_UPDATE_ESTUDIANTE = 
        "actualizar_estudiante"; 

    
    private Estudiante mapearEstudiante(ResultSet rs) throws SQLException {
        Estudiante estudiante = new Estudiante();
        estudiante.setEstudianteId(rs.getInt("estudiante_id"));
        estudiante.setIdentificacion(rs.getString("identificacion"));
        estudiante.setNombre(rs.getString("nombre"));
        estudiante.setCorreoInstitucional(rs.getString("correo_institucional"));
        estudiante.setCorreoPersonal(rs.getString("correo_personal"));
        estudiante.setTelefono(rs.getString("telefono"));
        estudiante.setEsVocero(rs.getBoolean("es_vocero"));
        estudiante.setComentarios(rs.getString("comentarios"));
        estudiante.setTipoDocumento(rs.getString("tipo_documento"));
        estudiante.setGenero(rs.getString("genero"));
        return estudiante;
    }

    
    public List<Estudiante> obtenerTodos() {
        List<Estudiante> estudiantes = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall(SP_SELECT_ALL);
             ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {
                estudiantes.add(mapearEstudiante(rs));
            }
        } catch (SQLException e) {
            System.err.println("  Error al leer  " + e.getMessage());
        }
        return estudiantes;
    }
    
    
    public Estudiante obtenerPorId(int id) {
        Estudiante estudiante = null;
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall(SP_SELECT_BY_ID)) {

            cs.setInt(1, id); 

            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    estudiante = mapearEstudiante(rs); 
                }
            }
        } catch (SQLException e) {
            System.err.println(" error obtener pot id" + e.getMessage());
        }
        return estudiante;
    }
    
    
    public boolean insertar(Estudiante estudiante) {
        boolean filaInsertada = false;
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall(SP_INSERT_ESTUDIANTE)) {
            
            
            cs.setString(1, estudiante.getIdentificacion());
            cs.setString(2, estudiante.getNombre());
            cs.setString(3, estudiante.getCorreoInstitucional());
            cs.setString(4, estudiante.getCorreoPersonal());
            cs.setString(5, estudiante.getTelefono());
            cs.setBoolean(6, estudiante.esVocero());
            cs.setString(7, estudiante.getTipoDocumento());
            cs.setString(8, estudiante.getGenero());
            cs.setString(9, estudiante.getComentarios());

            cs.execute();
            filaInsertada = true; 
            
        } catch (SQLException e) {
            System.err.println("error al insertar" + e.getMessage());
        }
        return filaInsertada;
    }
    
    public boolean actualizar(Estudiante estudiante) {
        boolean filaActualizada = false;
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall(SP_UPDATE_ESTUDIANTE)) {
            
            cs.setInt(1, estudiante.getEstudianteId()); 
            
            cs.setString(2, estudiante.getIdentificacion());
            cs.setString(3, estudiante.getNombre());
            cs.setString(4, estudiante.getCorreoInstitucional());
            cs.setString(5, estudiante.getCorreoPersonal());
            cs.setString(6, estudiante.getTelefono());
            cs.setBoolean(7, estudiante.esVocero());
            cs.setString(8, estudiante.getTipoDocumento());
            cs.setString(9, estudiante.getGenero());
            cs.setString(10, estudiante.getComentarios());

            cs.execute();
            filaActualizada = true; 
            
        } catch (SQLException e) {
            System.err.println("error al actulizar" + e.getMessage());
        }
        return filaActualizada;
    }
}