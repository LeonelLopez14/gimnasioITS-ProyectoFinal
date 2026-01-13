
package com.mycompany.gimnasioits.IGU.Inscripcion;


import com.mycompany.gimnasioits.IGU.Principal.MenuPrincipal;
import com.mycompany.gimnasioits.Logica.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URL;


public class InscripcionFormulario extends JFrame {

    private final ServiciosSocio socioServicio = new ServiciosSocio();
    private final ServiciosClase claseServicio = new ServiciosClase();
    private final ServiciosInscripcion inscripcionServicio = new ServiciosInscripcion();

    private JComboBox<Socio> cbSocios;
    private JComboBox<Clase> cbClases;

    public InscripcionFormulario() {
        setTitle("ITS GIM - Inscripción de Socios");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        iniciarIGU();
    }

    private void iniciarIGU() {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR ---
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(33, 37, 41));
        JLabel titulo = new JLabel("INSCRIPCIÓN A ACTIVIDADES GRUPALES", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL LATERAL ---
        JPanel panelInfo = new JPanel(new BorderLayout());
        panelInfo.setBackground(Color.WHITE);
        panelInfo.setPreferredSize(new Dimension(200, 0));
        
        try {
            URL url = getClass().getResource("/imagenes/logo_ITS.png");
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(160, 90, Image.SCALE_SMOOTH);
                panelInfo.add(new JLabel(new ImageIcon(img)), BorderLayout.NORTH);
            }
        } catch (Exception e) {}

        JTextArea txtAviso = new JTextArea("\n  Recordatorio:\n  - Máximo 30 alumnos.\n  - Validar membresía.\n  - Solo socios con\n    carne de salud.");
        txtAviso.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        txtAviso.setEditable(false);
        panelInfo.add(txtAviso, BorderLayout.CENTER);
        add(panelInfo, BorderLayout.WEST);

        // --- PANEL CENTRAL ---
        JPanel panelCentro = new JPanel(new GridLayout(2, 2, 10, 40));
        panelCentro.setBackground(colorFondo);
        panelCentro.setBorder(new EmptyBorder(50, 40, 50, 40));

        cbSocios = new JComboBox<>();
        cargarSocios();

        cbClases = new JComboBox<>();
        cargarClases();

        panelCentro.add(new JLabel("Seleccionar Socio:"));
        panelCentro.add(cbSocios);
        panelCentro.add(new JLabel("Seleccionar Clase:"));
        panelCentro.add(cbClases);

        add(panelCentro, BorderLayout.CENTER);

        // --- PANEL INFERIOR ---
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        panelInferior.setBackground(Color.WHITE);

        JButton btnVolver = new JButton("Volver al Menú Principal");
        btnVolver.addActionListener(e -> {
            new MenuPrincipal().setVisible(true);
            this.dispose();
        });

        JButton btnInscribir = new JButton("Confirmar Inscripción");
        btnInscribir.setBackground(new Color(0, 123, 255));
        btnInscribir.setForeground(Color.WHITE);
        btnInscribir.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnInscribir.setPreferredSize(new Dimension(180, 40));
        btnInscribir.addActionListener(e -> inscribir());

        panelInferior.add(btnVolver);
        panelInferior.add(btnInscribir);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void cargarSocios() {
        for (Socio s : socioServicio.listar()) {
            cbSocios.addItem(s);
        }
    }

    private void cargarClases() {
        cbClases.removeAllItems();
        for (Clase c : claseServicio.listar()) {
            cbClases.addItem(c);
        }
    }

    private void inscribir() {
        try {
            Socio s = (Socio) cbSocios.getSelectedItem();
            Clase c = (Clase) cbClases.getSelectedItem();

            if (s == null || c == null) {
                throw new Exception("Debe seleccionar un socio y una clase.");
            }

            inscripcionServicio.inscribir(s, c);
            JOptionPane.showMessageDialog(this, "Inscripción exitosa para: " + s.getNombre());
            
            new MenuPrincipal().setVisible(true);
            dispose();

        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Cupo Agotado", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}

