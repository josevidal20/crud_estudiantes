package com.example.view;
import com.example.controller.DocenteController;
import com.example.model.Docente;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DocenteView extends JFrame {

    private final DocenteController controller;
    private JTable docenteTable;
    private DefaultTableModel tableModel;
    private JButton btnNuevo, btnActualizar, btnEliminar;

    public DocenteView(DocenteController controller) {
        this.controller = controller;
        
        setTitle("Gestión de Docentes - Control Académico");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setSize(900, 600);
        setLocationRelativeTo(null); 

        initComponents();
        loadDocentes(); 
    }

    private void initComponents() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        btnNuevo = new JButton(" Nuevo Docente");
        btnActualizar = new JButton(" Actualizar");
        btnEliminar = new JButton(" Eliminar");
        
        btnNuevo.addActionListener(e -> openNewDocenteForm());
        btnActualizar.addActionListener(e -> openEditDocenteForm());
        btnEliminar.addActionListener(e -> deleteDocente());
        
        buttonPanel.add(btnNuevo);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnEliminar);
        
        String[] columnNames = {"ID", "Identificación", "Nombre", "Correo", "Título", "Idiomas"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override 
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        docenteTable = new JTable(tableModel);
        docenteTable.setPreferredScrollableViewportSize(new Dimension(880, 500));
        JScrollPane scrollPane = new JScrollPane(docenteTable);
        
        this.setLayout(new BorderLayout());
        this.add(buttonPanel, BorderLayout.NORTH);
        this.add(scrollPane, BorderLayout.CENTER);
    }
    
    
    public void loadDocentes() {
        tableModel.setRowCount(0); 

        List<Docente> docentes = controller.obtenerTodos(); 

        for (Docente doc : docentes) {
            Object[] rowData = {
                doc.getDocenteId(),
                doc.getIdentificacion(),
                doc.getNombreDocente(),
                doc.getCorreo(),
                doc.getTituloEstudios(),
                doc.getIdiomas()
            };
            tableModel.addRow(rowData);
        }
    }
    
    private void openNewDocenteForm() {
        DocenteForm form = new DocenteForm(this, controller);
        form.setVisible(true);
    }
    
    private void openEditDocenteForm() {
        int selectedRow = docenteTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                " selecciona un docente de la tabla para editar", 
                "Selección Requerida", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer docenteId = (Integer) tableModel.getValueAt(selectedRow, 0);
        Docente docenteToEdit = controller.obtenerDocentePorId(docenteId);

        if (docenteToEdit != null) {
            DocenteForm form = new DocenteForm(this, controller, docenteToEdit); 
            form.setVisible(true);
        } else {
             JOptionPane.showMessageDialog(this, 
                "Error No se encontró el docente con ID " + docenteId, 
                "Error de Búsqueda", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteDocente() {
        int selectedRow = docenteTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "selecciona un docente de la tabla para eliminar.", 
                "Selección Requerida", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer docenteId = (Integer) tableModel.getValueAt(selectedRow, 0);
        String nombre = (String) tableModel.getValueAt(selectedRow, 2);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Estás seguro de que deseas eliminar al docente'" + nombre + "' ID: " + docenteId + "  podría fallar si tiene cursos asignados", 
            "Confirmar Eliminación", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.eliminarDocente(docenteId)) {
                JOptionPane.showMessageDialog(this, 
                    "Docente eliminado exitosamente.", 
                    "Operación Exitosa", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadDocentes(); 
            } else {
                loadDocentes(); 
            }
        }
    }
}