package com.example.view;
import com.example.controller.DocenteController;
import com.example.model.Docente;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class DocenteForm extends JDialog {

    private final DocenteView parentView;
    private final DocenteController controller;
    private Docente currentDocente; 

    private JTextField txtIdentificacion, txtNombre, txtCorreo, txtTituloEstudios, txtIdiomas;
    private JComboBox<String> cmbTipoDocumento, cmbGenero;
    private JTextArea txtCertificaciones;
    private JButton btnGuardar;

    public DocenteForm(DocenteView parentView, DocenteController controller) {
        this(parentView, controller, null);
    }
    
    public DocenteForm(DocenteView parentView, DocenteController controller, Docente docenteToEdit) {
        super(parentView, docenteToEdit == null ? "Nuevo Docente" : "Editar Docente", true); 
        this.parentView = parentView;
        this.controller = controller;
        this.currentDocente = docenteToEdit; 

        setSize(500, 550);
        setLocationRelativeTo(parentView);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); 
        
        initComponents();
        
        if (currentDocente != null) {
            loadDocenteData(currentDocente);
        }
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new GridLayout(9, 2, 10, 10));

        txtIdentificacion = new JTextField(20);
        txtNombre = new JTextField(20);
        txtCorreo = new JTextField(20);
        txtTituloEstudios = new JTextField(20);
        txtIdiomas = new JTextField(20);
        txtCertificaciones = new JTextArea(4, 20);
        cmbTipoDocumento = new JComboBox<>(new String[]{"CC", "TI", "CE", "PA"});
        cmbGenero = new JComboBox<>(new String[]{"Femenino", "Masculino", "Otro"});
        btnGuardar = new JButton(" Guardar");
        btnGuardar.addActionListener(e -> saveDocente());

        mainPanel.add(new JLabel("Nombre Completo:")); mainPanel.add(txtNombre);
        mainPanel.add(new JLabel("Identificación:")); mainPanel.add(txtIdentificacion);
        mainPanel.add(new JLabel("Tipo Documento:")); mainPanel.add(cmbTipoDocumento);
        mainPanel.add(new JLabel("Género:")); mainPanel.add(cmbGenero);
        mainPanel.add(new JLabel("Correo:")); mainPanel.add(txtCorreo);
        mainPanel.add(new JLabel("Título de Estudios:")); mainPanel.add(txtTituloEstudios);
        mainPanel.add(new JLabel("Idiomas ")); mainPanel.add(txtIdiomas);
        mainPanel.add(new JLabel("Certificaciones:")); 
        JScrollPane scrollCertif = new JScrollPane(txtCertificaciones);
        mainPanel.add(scrollCertif);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(btnGuardar);

        this.setLayout(new BorderLayout(10, 10)); 
        this.add(mainPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void loadDocenteData(Docente doc) {
        txtIdentificacion.setText(doc.getIdentificacion());
        txtNombre.setText(doc.getNombreDocente());
        txtCorreo.setText(doc.getCorreo());
        txtTituloEstudios.setText(doc.getTituloEstudios());
        txtIdiomas.setText(doc.getIdiomas());
        txtCertificaciones.setText(doc.getCertificaciones());
        cmbTipoDocumento.setSelectedItem(doc.getTipoIdentificacion());
        cmbGenero.setSelectedItem(doc.getGenero());
        
        btnGuardar.setText(" Guardar Cambios");
        setTitle("Editar Docente" + doc.getDocenteId() + "");
    }

    private void saveDocente() {
        try {
            boolean esEdicion = (currentDocente != null && currentDocente.getDocenteId() > 0);
            
            Docente docente = esEdicion ? currentDocente : new Docente();
            
            docente.setNombreDocente(txtNombre.getText());
            docente.setIdentificacion(txtIdentificacion.getText());
            docente.setCorreo(txtCorreo.getText());
            docente.setTituloEstudios(txtTituloEstudios.getText());
            docente.setIdiomas(txtIdiomas.getText());
            docente.setCertificaciones(txtCertificaciones.getText());
            docente.setTipoIdentificacion((String) cmbTipoDocumento.getSelectedItem());
            docente.setGenero((String) cmbGenero.getSelectedItem());
            
            boolean exito;
            String mensaje;
            
            if (esEdicion) {
                exito = controller.actualizarDocente(docente);
                mensaje = "Docente '" + docente.getNombreDocente() + "' actualizado exitosamente.";
            } else {
                exito = controller.crearDocente(docente);
                mensaje = "Docente '" + docente.getNombreDocente() + "' creado exitosamente.";
            }
            
            if (exito) {
                JOptionPane.showMessageDialog(this, mensaje, "Operación Exitosa", JOptionPane.INFORMATION_MESSAGE);
                parentView.loadDocentes(); 
                this.dispose(); 
            } else {
                 JOptionPane.showMessageDialog(this, 
                    "Error al procesar la operación, Revisa la consola o verifica duplicados ", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al procesar el formulario: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}