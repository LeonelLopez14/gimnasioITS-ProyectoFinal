
package com.mycompany.gimnasioits.IGU.Reportes;

import com.mycompany.gimnasioits.Logica.ServiciosSocio;
import com.mycompany.gimnasioits.Logica.Socio;
import com.mycompany.gimnasioits.Logica.TipoDeSocio;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportesSociosPorTipos extends JFrame {

    private final ServiciosSocio service = new ServiciosSocio();
    private JTable tabla;
    private DefaultTableModel modelo;
    private JComboBox<TipoDeSocio> cbTipo;

    public ReportesSociosPorTipos() {
        setTitle("ITS GIM - Clasificación de Socios por Categoría");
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
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(33, 37, 41));
        panelSuperior.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel titulo = new JLabel("SOCIOS POR CATEGORÍA", SwingConstants.LEFT);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelFiltro.setOpaque(false);
        
        cbTipo = new JComboBox<>(TipoDeSocio.values());
        
        JButton btnVer = new JButton("Filtrar Socios");
        btnVer.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnVer.addActionListener(e -> cargar());

        panelFiltro.add(new JLabel("<html><font color='white'>Seleccionar Tipo: </font></html>"));
        panelFiltro.add(cbTipo);
        panelFiltro.add(btnVer);

        panelSuperior.add(titulo, BorderLayout.WEST);
        panelSuperior.add(panelFiltro, BorderLayout.EAST);
        add(panelSuperior, BorderLayout.NORTH);

        // --- TABLA DE RESULTADOS ---
        modelo = new DefaultTableModel(
                new String[]{"Documento (Cédula)", "Nombre Completo", "Categoría de Socio"}, 0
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
        TipoDeSocio tipo = (TipoDeSocio) cbTipo.getSelectedItem();
        
        if (tipo == null) return;

        List<Socio> lista = service.listar().stream()
                .filter(s -> s.getTipo() == tipo)
                .toList();

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay socios registrados en la categoría: " + tipo);
        }

        for (Socio s : lista) {
            modelo.addRow(new Object[]{
                    s.getCedula(),
                    s.getNombre(),
                    s.getTipo().toString()
            });
        }
    }
}