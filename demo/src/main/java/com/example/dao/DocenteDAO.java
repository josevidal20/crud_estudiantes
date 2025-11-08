package com.example.dao;

import com.example.config.DatabaseConnection;
import com.example.model.Docente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DocenteDAO {

    private static final String SP_SELECT_ALL = "listar_docentes";
    private static final String SP_SELECT_BY_ID = "obtener_docente";
    private static final String SP_INSERT = 
        "crear_docente"; 
    private static final String SP_UPDATE = 
        "actualizar_docente"; 
    private static final String SP_DELETE = "eliminar_docente";

    
    private Docente mapearDocente(ResultSet rs) throws SQLException {
        Docente docente = new Docente();
        docente.setDocenteId(rs.getInt("docente_id"));
        docente.setNombreDocente(rs.getString("nombre_docente"));
        docente.setIdentificacion(rs.getString("identificacion"));
        docente.setTipoIdentificacion(rs.getString("tipo_identificacion"));
        docente.setGenero(rs.getString("genero"));
        docente.setCorreo(rs.getString("correo"));
        docente.setTituloEstudios(rs.getString("titulo_estudios"));
        docente.setIdiomas(rs.getString("idiomas"));
        docente.setCertificaciones(rs.getString("notas "));
        return docente;
    }

    public boolean insertar(Docente docente) {
        boolean exito = false;
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall(SP_INSERT)) {
            
            cs.setString(1, docente.getNombreDocente());
            cs.setString(2, docente.getIdentificacion());
            cs.setString(3, docente.getTipoIdentificacion());
            cs.setString(4, docente.getGenero());
            cs.setString(5, docente.getCorreo());
            cs.setString(6, docente.getTituloEstudios());
            cs.setString(7, docente.getIdiomas());
            cs.setString(8, docente.getCertificaciones());

            cs.execute();
            exito = true; 
        } catch (SQLException e) {
            System.err.println("  Error Insertar  Docente " + e.getMessage());
        }
        return exito;
    }

    public List<Docente> obtenerTodos() {
        List<Docente> docentes = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall(SP_SELECT_ALL);
             ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {
                docentes.add(mapearDocente(rs));
            }
        } catch (SQLException e) {
            System.err.println(" Error leer Docentes " + e.getMessage());
        }
        return docentes;
    }

    public Docente obtenerPorId(int id) {
        Docente docente = null;
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall(SP_SELECT_BY_ID)) {

            cs.setInt(1, id);

            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    docente = mapearDocente(rs); 
                }
            }
        } catch (SQLException e) {
            System.err.println("Error conseguir  Docente  " + e.getMessage());
        }
        return docente;
    }

    public boolean actualizar(Docente docente) {
        boolean exito = false;
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall(SP_UPDATE)) {
            
            cs.setInt(1, docente.getDocenteId()); 
            cs.setString(2, docente.getNombreDocente());
            cs.setString(3, docente.getIdentificacion());
            cs.setString(4, docente.getTipoIdentificacion());
            cs.setString(5, docente.getGenero());
            cs.setString(6, docente.getCorreo());
            cs.setString(7, docente.getTituloEstudios());
            cs.setString(8, docente.getIdiomas());
            cs.setString(9, docente.getCertificaciones());

            cs.execute();
            exito = true; 
        } catch (SQLException e) {
            System.err.println(" Error actulizar  Docente " + e.getMessage());
        }
        return exito;
    }

    public boolean eliminar(int id) {
        boolean exito = false;
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall(SP_DELETE)) {
            
            cs.setInt(1, id);

            cs.execute(); 
            exito = true;
            
        } catch (SQLException e) {
            System.err.println("DAO Error borrar  Docente " + e.getMessage());
             JOptionPane.showMessageDialog(null, 
                "Error al eliminar el docente: " + e.getMessage() + ". Asegúrate de que no tenga cursos asignados.", 
                "Error de Integridad", 
                JOptionPane.ERROR_MESSAGE);
        }
        return exito;
    }
}