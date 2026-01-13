
package com.mycompany.gimnasioits.IGU.Reportes;

import com.mycompany.gimnasioits.Logica.Clase;
import com.mycompany.gimnasioits.Logica.Inscripcion;
import com.mycompany.gimnasioits.Logica.ServiciosClase;
import com.mycompany.gimnasioits.Logica.ServiciosInscripcion;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReportesInscriptosPorClase extends JFrame {

    private final ServiciosClase claseServicio = new ServiciosClase();
    private final ServiciosInscripcion inscripcionServicio = new ServiciosInscripcion();

    private JComboBox<Clase> cbClases;
    private JTable tabla;
    private DefaultTableModel modelo;

    public ReportesInscriptosPorClase() {
        setTitle("ITS GIM - Listado de Alumnos por Actividad");
        setSize(900, 500); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        iniciarIGU();
    }

    private void iniciarIGU() {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR ---
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(33, 37, 41));
        panelSuperior.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel titulo = new JLabel("LISTA DE ASISTENCIA POR CLASE", SwingConstants.LEFT);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelFiltro.setOpaque(false);
        
        cbClases = new JComboBox<>();
        for (Clase c : claseServicio.listar()) {
            cbClases.addItem(c);
        }

        JButton btnVer = new JButton("Ver Inscriptos");
        btnVer.setFont(new Font("Segoe UI", Font.BOLD, 12)); 
        btnVer.addActionListener(e -> cargar());

        panelFiltro.add(new JLabel("<html><font color='white'>Seleccionar Clase: </font></html>"));
        panelFiltro.add(cbClases);
        panelFiltro.add(btnVer);

        panelSuperior.add(titulo, BorderLayout.WEST);
        panelSuperior.add(panelFiltro, BorderLayout.EAST);
        add(panelSuperior, BorderLayout.NORTH);

        // --- TABLA DE ALUMNOS ---
        modelo = new DefaultTableModel(
                new String[]{"Nombre del Socio", "Documento / Cédula", "Fecha de Inscripción"}, 0
        ) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        
        tabla = new JTable(modelo);
        tabla.setRowHeight(30);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(new EmptyBorder(20, 30, 20, 30));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // --- PANEL INFERIOR  ---
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 30, 15));
        panelInferior.setBackground(Color.WHITE);

        JButton btnVolver = new JButton("Volver al Menú de Reportes");
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13)); 
        btnVolver.setPreferredSize(new Dimension(230, 40));
        
        btnVolver.addActionListener(e -> {
            new ReportesMenu().setVisible(true);
            this.dispose();
        });

        panelInferior.add(btnVolver);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void cargar() {
        modelo.setRowCount(0);
        Clase c = (Clase) cbClases.getSelectedItem();

        if (c == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una clase válida.");
            return;
        }

        java.util.List<Inscripcion> inscripciones = inscripcionServicio.buscarPorClase(c.getId());
        
        if (inscripciones.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay socios inscriptos en esta clase todavía.");
        }

        for (Inscripcion i : inscripciones) {
            modelo.addRow(new Object[]{
                    i.getSocio().getNombre(),
                    i.getSocio().getCedula(), 
                    i.getFecha()
            });
        }
    }
}