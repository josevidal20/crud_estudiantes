package com.example.view;
import com.example.controller.EstudianteController;
import com.example.model.Estudiante;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EstudianteView extends JFrame {

    private final EstudianteController controller;
    private JTable estudianteTable;
    private DefaultTableModel tableModel;
    private JButton btnNuevo;
    private JButton btnActualizar;

    public EstudianteView(EstudianteController controller) {
        this.controller = controller;
        
        setTitle("Gestión de Estudiantes - Control Académico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); 

        initComponents();
        loadEstudiantes(); 
    }

    private void initComponents() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        btnNuevo = new JButton("Nuevo Estudiante");
        btnActualizar = new JButton(" Actualizar");
        
        btnNuevo.addActionListener(e -> openNewEstudianteForm());
        btnActualizar.addActionListener(e -> openEditEstudianteForm());
        
        buttonPanel.add(btnNuevo);
        buttonPanel.add(btnActualizar);
        
        String[] columnNames = {"ID", "Identificación", "Nombre", "Correo Inst", "Teléfono", "Vocero"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override 
            public boolean isCellEditable(int row, int column) { return false; }
            @Override 
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 5) return Boolean.class;
                return super.getColumnClass(columnIndex);
            }
        };
        
        estudianteTable = new JTable(tableModel);
        estudianteTable.setPreferredScrollableViewportSize(new Dimension(780, 500));
        JScrollPane scrollPane = new JScrollPane(estudianteTable);
        
        this.setLayout(new BorderLayout());
        this.add(buttonPanel, BorderLayout.NORTH);
        this.add(scrollPane, BorderLayout.CENTER);
    }
    
    
    public void loadEstudiantes() {
        tableModel.setRowCount(0); 

        List<Estudiante> estudiantes = controller.obtenerTodos(); 

        for (Estudiante est : estudiantes) {
            Object[] rowData = {
                est.getEstudianteId(),
                est.getIdentificacion(),
                est.getNombre(),
                est.getCorreoInstitucional(),
                est.getTelefono(),
                est.esVocero()
            };
            tableModel.addRow(rowData);
        }
    }
    
    
    private void openNewEstudianteForm() {
        EstudianteForm form = new EstudianteForm(this, controller);
        form.setVisible(true);
    }
    
   
    private void openEditEstudianteForm() {
        int selectedRow = estudianteTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "selecciona un estudiante de la tabla para editar.", 
                "Selección Requerida", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer estudianteId = (Integer) tableModel.getValueAt(selectedRow, 0);

        Estudiante estudianteToEdit = controller.obtenerEstudiantePorId(estudianteId);

        if (estudianteToEdit != null) {
            EstudianteForm form = new EstudianteForm(this, controller, estudianteToEdit); 
            form.setVisible(true);
        } else {
             JOptionPane.showMessageDialog(this, 
                "Error, No se encontró el estudiante con ID " + estudianteId, 
                "Error de Búsqueda", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}