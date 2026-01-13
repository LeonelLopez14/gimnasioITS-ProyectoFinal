
package com.mycompany.gimnasioits.IGU.Principal;



import com.mycompany.gimnasioits.IGU.Clase.ClaseMenu;
import com.mycompany.gimnasioits.IGU.Inscripcion.InscripcionFormulario;
import com.mycompany.gimnasioits.IGU.Profesor.ProfesorMenu;
import com.mycompany.gimnasioits.IGU.Reportes.ReportesMenu;
import com.mycompany.gimnasioits.IGU.Socio.SocioMenu;


import javax.swing.*;
import java.awt.*;
import java.net.URL;
import javax.swing.border.EmptyBorder;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("ITS GIM - Sistema de Gestión");
        setSize(800, 500); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        iniciarIGU();
    }

    private void iniciarIGU() {
       
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR ---
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(33, 37, 41));
        JLabel titulo = new JLabel("ITS GIMNASIO - PANEL DE CONTROL", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(20, 0, 20, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL IZQUIERDO ---
        JPanel panelLogo = new JPanel(new BorderLayout());
        panelLogo.setBackground(Color.WHITE);
        panelLogo.setPreferredSize(new Dimension(300, 0));

        try {
        URL url = getClass().getResource("/imagenes/logo_ITS.png");
        if (url != null) {
        ImageIcon icon = new ImageIcon(url);
        Image img = icon.getImage().getScaledInstance(250, 150, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(img));
        panelLogo.add(lblLogo, BorderLayout.CENTER);
        } else {
        System.out.println("No se encontró el archivo en resources");
        panelLogo.add(new JLabel("ITS GIM", SwingConstants.CENTER));
        }
}    catch (Exception e) {
        panelLogo.add(new JLabel("Error al cargar logo"), BorderLayout.CENTER);
}
        add(panelLogo, BorderLayout.WEST);

        // --- PANEL CENTRAL ---
        JPanel panelCentrales = new JPanel(new GridLayout(5, 1, 15, 15));
        panelCentrales.setBackground(colorFondo);
        panelCentrales.setBorder(new EmptyBorder(40, 50, 40, 50));

        JButton btnSocios = crearBotonEstilizado("Gestión de Socios");
        JButton btnProfesores = crearBotonEstilizado("Gestión de Profesores");
        JButton btnClases = crearBotonEstilizado("Gestión de Clases");
        JButton btnInscripcion = crearBotonEstilizado("Inscribir Socio a Clase");
        JButton btnReportes = crearBotonEstilizado("Reportes y Estadísticas");

        
        btnSocios.addActionListener(e -> {
            new SocioMenu().setVisible(true);
            this.dispose();        
        });
        
        btnProfesores.addActionListener(e -> {
            new ProfesorMenu().setVisible(true);
            this.dispose();  
        });
        
        btnClases.addActionListener(e -> {
            new ClaseMenu().setVisible(true);
            this.dispose();  
        });
        
        btnInscripcion.addActionListener(e -> {
            new InscripcionFormulario().setVisible(true);
            this.dispose();  
        });
        
        btnReportes.addActionListener(e -> {
            new ReportesMenu().setVisible(true);
            this.dispose();  
        });

        panelCentrales.add(btnSocios);
        panelCentrales.add(btnProfesores);
        panelCentrales.add(btnClases);
        panelCentrales.add(btnInscripcion);
        panelCentrales.add(btnReportes);

        add(panelCentrales, BorderLayout.CENTER);

        // --- PANEL INFERIOR  ---
        JLabel abajo = new JLabel("Proyecto 2° BT Informática - 2025", SwingConstants.CENTER);
        abajo.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        abajo.setForeground(Color.GRAY);
        abajo.setBorder(new EmptyBorder(10, 10, 10, 10));
        add(abajo, BorderLayout.SOUTH);
    }

    
    private JButton crearBotonEstilizado(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBackground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        return btn;
    }
}