
package com.mycompany.gimnasioits.IGU.Clase;


import com.mycompany.gimnasioits.IGU.Principal.MenuPrincipal;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URL;

public class ClaseMenu extends JFrame {

    public ClaseMenu() {
        setTitle("ITS GIM - Gestión de Actividades");
        setSize(800, 500); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        iniciarIGU();
    }

    private void iniciarIGU() {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR  ---
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(33, 37, 41));
        JLabel titulo = new JLabel("GESTIÓN DE CLASES Y SALONES", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(20, 0, 20, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL IZQUIERDO ---
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBackground(Color.WHITE);
        panelIzquierdo.setPreferredSize(new Dimension(300, 0));
        
        try {
            URL url = getClass().getResource("/imagenes/logo_ITS.png");
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(250, 150, Image.SCALE_SMOOTH);
                panelIzquierdo.add(new JLabel(new ImageIcon(img)), BorderLayout.CENTER);
            }
        } catch (Exception e) {
            panelIzquierdo.add(new JLabel("ITS GIM", SwingConstants.CENTER));
        }
        add(panelIzquierdo, BorderLayout.WEST);

        // --- PANEL CENTRAL  ---
        JPanel panelCentral = new JPanel(new GridLayout(3, 1, 15, 15));
        panelCentral.setBackground(colorFondo);
        panelCentral.setBorder(new EmptyBorder(60, 50, 60, 50));

        JButton btnListado = crearBotonEstilizado("Ver Cronograma de Clases");
        JButton btnNuevo = crearBotonEstilizado("Programar Nueva Clase");
        JButton btnVolver = crearBotonEstilizado("Volver al Menú Principal");
        
        btnVolver.setForeground(new Color(150, 0, 0)); 

        btnListado.addActionListener(e -> {
        
        ClaseListado lista = new ClaseListado();
        lista.setVisible(true);
        
        this.setVisible(false);
        this.dispose(); 
});

        btnNuevo.addActionListener(e -> {
            new ClaseFormulario(null).setVisible(true);
            this.dispose();
        });

        btnVolver.addActionListener(e -> {
            new MenuPrincipal().setVisible(true);
            this.dispose();
        });

        panelCentral.add(btnListado);
        panelCentral.add(btnNuevo);
        panelCentral.add(btnVolver);

        add(panelCentral, BorderLayout.CENTER);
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
