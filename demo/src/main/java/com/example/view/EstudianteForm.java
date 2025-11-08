package com.example.view;
import com.example.controller.EstudianteController;
import com.example.model.Estudiante;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class EstudianteForm extends JDialog {

    private final EstudianteView parentView;
    private final EstudianteController controller;
    private Estudiante currentEstudiante;

    private JTextField txtIdentificacion, txtNombre, txtCorreoInst, txtCorreoPers, txtTelefono;
    private JCheckBox chkEsVocero;
    private JComboBox<String> cmbTipoDocumento, cmbGenero;
    private JTextArea txtComentarios;
    private JButton btnGuardar;

    public EstudianteForm(EstudianteView parentView, EstudianteController controller) {
        this(parentView, controller, null);
    }
    
    public EstudianteForm(EstudianteView parentView, EstudianteController controller, Estudiante estudianteToEdit) {
        super(parentView, estudianteToEdit == null ? "Nuevo Estudiante" : "Editar Estudiante", true); 
        this.parentView = parentView;
        this.controller = controller;
        this.currentEstudiante = estudianteToEdit; 

        setSize(450, 500);
        setLocationRelativeTo(parentView);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); 
        
        initComponents();
        
        if (currentEstudiante != null) {
            loadEstudianteData(currentEstudiante);
        }
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new GridLayout(10, 2, 10, 10));

        txtIdentificacion = new JTextField(20);
        txtNombre = new JTextField(20);
        txtCorreoInst = new JTextField(20);
        txtCorreoPers = new JTextField(20);
        txtTelefono = new JTextField(20);
        chkEsVocero = new JCheckBox("Sí, es vocero");
        txtComentarios = new JTextArea(3, 20);
        cmbTipoDocumento = new JComboBox<>(new String[]{"CC", "TI", "CE", "PA"});
        cmbGenero = new JComboBox<>(new String[]{"Femenino", "Masculino", "Otro"});
        btnGuardar = new JButton(" Guardar");
        btnGuardar.addActionListener(e -> saveEstudiante());

        mainPanel.add(new JLabel("Identificación:")); mainPanel.add(txtIdentificacion);
        mainPanel.add(new JLabel("Tipo Documento:")); mainPanel.add(cmbTipoDocumento);
        mainPanel.add(new JLabel("Nombre Completo:")); mainPanel.add(txtNombre);
        mainPanel.add(new JLabel("Correo Institucional:")); mainPanel.add(txtCorreoInst);
        mainPanel.add(new JLabel("Correo Personal:")); mainPanel.add(txtCorreoPers);
        mainPanel.add(new JLabel("Teléfono:")); mainPanel.add(txtTelefono);
        mainPanel.add(new JLabel("Género:")); mainPanel.add(cmbGenero);
        mainPanel.add(new JLabel("Vocero:")); mainPanel.add(chkEsVocero);
        mainPanel.add(new JLabel("Comentarios:")); 
        JScrollPane scrollComentarios = new JScrollPane(txtComentarios);
        mainPanel.add(scrollComentarios);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(btnGuardar);

        this.setLayout(new BorderLayout(10, 10)); 
        this.add(mainPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void loadEstudianteData(Estudiante est) {
        txtIdentificacion.setText(est.getIdentificacion());
        txtNombre.setText(est.getNombre());
        txtCorreoInst.setText(est.getCorreoInstitucional());
        txtCorreoPers.setText(est.getCorreoPersonal());
        txtTelefono.setText(est.getTelefono());
        chkEsVocero.setSelected(est.esVocero());
        txtComentarios.setText(est.getComentarios());
        cmbTipoDocumento.setSelectedItem(est.getTipoDocumento());
        cmbGenero.setSelectedItem(est.getGenero());
        
        btnGuardar.setText(" Guardar Cambios");
        setTitle("Editar Estudiante ID " + est.getEstudianteId() + "");
    }

    
    private void saveEstudiante() {
        try {
            boolean esEdicion = (currentEstudiante != null && currentEstudiante.getEstudianteId() > 0);
            
            Estudiante estudiante = esEdicion ? currentEstudiante : new Estudiante();
            
            estudiante.setIdentificacion(txtIdentificacion.getText());
            estudiante.setNombre(txtNombre.getText());
            estudiante.setCorreoInstitucional(txtCorreoInst.getText());
            estudiante.setCorreoPersonal(txtCorreoPers.getText());
            estudiante.setTelefono(txtTelefono.getText());
            estudiante.setEsVocero(chkEsVocero.isSelected());
            estudiante.setComentarios(txtComentarios.getText());
            estudiante.setTipoDocumento((String) cmbTipoDocumento.getSelectedItem());
            estudiante.setGenero((String) cmbGenero.getSelectedItem());
            
            boolean exito;
            String mensaje;
            
            if (esEdicion) {
                exito = controller.actualizarEstudiante(estudiante);
                mensaje = "Estudiante '" + estudiante.getNombre() + "' actualizado exitosamente.";
            } else {
                exito = controller.crearEstudiante(estudiante);
                mensaje = "Estudiante '" + estudiante.getNombre() + "' creado exitosamente.";
            }
            
            if (exito) {
                JOptionPane.showMessageDialog(this, mensaje, "Operación Exitosa", JOptionPane.INFORMATION_MESSAGE);
                parentView.loadEstudiantes(); 
                this.dispose(); 
            } else {
                 JOptionPane.showMessageDialog(this, 
                    "Error  Revisa la consola para errores de validación ", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al procesar el formulario " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}