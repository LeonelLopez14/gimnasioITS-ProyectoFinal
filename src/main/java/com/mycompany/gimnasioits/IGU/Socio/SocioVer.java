
package com.mycompany.gimnasioits.IGU.Socio;


import com.mycompany.gimnasioits.Logica.Socio;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.net.URL;

public class SocioVer extends JFrame {

    public SocioVer(Socio s) {
        setTitle("ITS GIM - Ficha del Socio");
        setSize(500, 600); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        iniciarIGU(s);
    }

    private void iniciarIGU(Socio s) {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR ---
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(33, 37, 41));
        JLabel titulo = new JLabel("FICHA INFORMATIVA DEL SOCIO", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL CENTRAL---
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(colorFondo);
        panelCentral.setBorder(new EmptyBorder(20, 40, 20, 40));

        try {
            URL url = getClass().getResource("/imagenes/logo_ITS.png");
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(120, 70, Image.SCALE_SMOOTH);
                JLabel lblLogo = new JLabel(new ImageIcon(img));
                lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
                panelCentral.add(lblLogo);
                panelCentral.add(Box.createRigidArea(new Dimension(0, 20)));
            }
        } catch (Exception e) {}

        JPanel panelDatos = new JPanel(new GridLayout(7, 1, 5, 5));
        panelDatos.setBackground(Color.WHITE);
        panelDatos.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(20, 20, 20, 20)
        ));

        panelDatos.add(crearDatoLabel("Cédula de Identidad:", s.getCedula()));
        panelDatos.add(crearDatoLabel("Nombre Completo:", s.getNombre()));
        panelDatos.add(crearDatoLabel("Categoría:", s.getTipo().toString()));
        panelDatos.add(crearDatoLabel("Dirección:", s.getDireccion()));
        panelDatos.add(crearDatoLabel("Teléfono:", s.getTelefono()));
        panelDatos.add(crearDatoLabel("E-mail:", s.getEmail()));
       
        JLabel lblEstado = new JLabel("Estado de Membresía: ACTIVO");
        lblEstado.setForeground(new Color(0, 150, 0));
        lblEstado.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panelDatos.add(lblEstado);

        panelCentral.add(panelDatos);
        add(panelCentral, BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSur.setBackground(Color.WHITE);
        panelSur.setBorder(new EmptyBorder(10, 0, 10, 0));

        JButton btnVolver = new JButton("Volver al Listado");
        btnVolver.setPreferredSize(new Dimension(200, 40));
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnVolver.addActionListener(e -> {
            new SocioListado().setVisible(true);
            this.dispose();
        });

        panelSur.add(btnVolver);
        add(panelSur, BorderLayout.SOUTH);
    }

    private JPanel crearDatoLabel(String titulo, String valor) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.setOpaque(false);
        JLabel lblTitulo = new JLabel(titulo + " ");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        p.add(lblTitulo);
        p.add(lblValor);
        return p;
    }
}