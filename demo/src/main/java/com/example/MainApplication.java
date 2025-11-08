package com.example;
import com.example.controller.DocenteController;
import com.example.controller.EstudianteController;
import com.example.view.DocenteView;
import com.example.view.EstudianteView;
import javax.swing.*;

import java.awt.Dimension; 

public class MainApplication {
    
    public static void main(String[] args) {
        
        System.out.println(" Sistema Académico ");
        
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                
                showMainLauncher();
                
                System.out.println("Interfaz  iniciada ");
            } catch (Exception e) {
                System.err.println("Error  " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
    
    private static void showMainLauncher() {
        JFrame launcherFrame = new JFrame(" Menú Principal");
        launcherFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        launcherFrame.setSize(300, 200);
        launcherFrame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JButton btnEstudiantes = new JButton("Estudiantes ");
        btnEstudiantes.setAlignmentX(JButton.CENTER_ALIGNMENT);
        btnEstudiantes.addActionListener(e -> {
            EstudianteController estController = new EstudianteController(); 
            EstudianteView estView = new EstudianteView(estController);
            estView.setVisible(true);
        });

        JButton btnDocentes = new JButton("Docentes ");
        btnDocentes.setAlignmentX(JButton.CENTER_ALIGNMENT);
        btnDocentes.addActionListener(e -> {
            DocenteController docController = new DocenteController();
            DocenteView docView = new DocenteView(docController);
            docView.setVisible(true);
        });

        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        panel.add(btnEstudiantes);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(btnDocentes);
        
        launcherFrame.add(panel);
        launcherFrame.setVisible(true);
    }
}