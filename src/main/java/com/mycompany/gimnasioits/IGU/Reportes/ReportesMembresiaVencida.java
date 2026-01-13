
package com.mycompany.gimnasioits.IGU.Reportes;

import com.mycompany.gimnasioits.Logica.ServiciosSocio;
import com.mycompany.gimnasioits.Logica.Socio;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportesMembresiaVencida extends JFrame {

    private final ServiciosSocio service = new ServiciosSocio();
    private JTable tabla;
    private DefaultTableModel modelo;

    public ReportesMembresiaVencida() {
        setTitle("ITS GIM - Control de Morosidad y Vencimientos");
        setSize(850, 500); 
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
        panelSuperior.setBackground(new Color(150, 0, 0));
        JLabel titulo = new JLabel("SOCIOS CON MEMBRESÍA VENCIDA", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        modelo = new DefaultTableModel(
                new String[]{"Documento (Cédula)", "Nombre Completo", "Último Pago Registrado", "Estado"}, 0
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

        // --- PANEL INFERIOR---
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 15));
        panelInferior.setBackground(Color.WHITE);

        JButton btnActualizar = new JButton("Refrescar Lista");
        btnActualizar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnActualizar.addActionListener(e -> cargar());

        JButton btnVolver = new JButton("Volver al Menú de Reportes");
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnVolver.setPreferredSize(new Dimension(230, 40));
        
        btnVolver.addActionListener(e -> {
            new ReportesMenu().setVisible(true);
            this.dispose();
        });

        panelInferior.add(btnActualizar);
        panelInferior.add(btnVolver);
        add(panelInferior, BorderLayout.SOUTH);

        cargar(); 
    }

    private void cargar() {
        modelo.setRowCount(0);
        List<Socio> lista = service.sociosMembresiaVencida();
        
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se encontraron socios con membresías vencidas.", "Información", JOptionPane.INFORMATION_MESSAGE);
        }

        for (Socio s : lista) {
            modelo.addRow(new Object[]{
                    s.getCedula(),
                    s.getNombre(),
                    s.getInicioMensualidad() != null ? s.getInicioMensualidad() : "Sin registros",
                    "VENCIDO"
            });
        }
    }
}
